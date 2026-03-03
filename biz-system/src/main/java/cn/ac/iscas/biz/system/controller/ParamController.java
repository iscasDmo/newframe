package cn.ac.iscas.biz.system.controller;

import cn.ac.iscas.biz.system.aop.AuditLogRecord;
import cn.ac.iscas.biz.system.model.SysParam;
import cn.ac.iscas.biz.system.service.SysParamService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author lirenshen
 * @version 1.0
 * @date 2021/2/26 14:37
 * @since jdk1.8
 */
@SuppressWarnings({"unused"})
@ApiV1RestController
@RequiredArgsConstructor
@RequestMapping("/params")
@Tag(name = "参数管理")
@SaCheckLogin
public class ParamController {
    private final SysParamService paramService;

    @Operation(summary = "获取表头")
    @GetMapping(value = "/getHeader", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:param:search")
    public TableHeaderResponse getTableHeader() throws BaseException {
        return paramService.getHeader();
    }

    @Operation(summary = "查询表格数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "查询条件",
            content = @Content(schema = @Schema(implementation = TableSearchRequest.class)))
    @PostMapping(value = "/getData", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:param:search")
    public TableResponse<SysParam> getData(@RequestBody TableSearchRequest request) throws ValidDataException {
        TableResponseData<SysParam> params = paramService.getData(request);
        TableResponse<SysParam> tableResponse = new TableResponse<>();
        tableResponse.setValue(params);
        return tableResponse;
    }

    @Operation(summary = "删除参数数据", description = "根据主键删除数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "id的集合",
            content = @Content(examples = @ExampleObject(value = "[123,124]")))
    @PostMapping("/del")
    @AuditLogRecord(value = "删除参数配置", module = "系统管理")
    @SaCheckPermission("sys:param:del")
    public ResponseEntity<Void> deleteData(@RequestBody List<Integer> ids) {
        paramService.batchDelete(ids);
        return ResponseEntity.ok();
    }

    @Operation(summary = "新增参数数据", description = "新增参数数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "新增的数据",
            content = @Content(schema = @Schema(implementation = SysParam.class)))
    @PostMapping("/data")
    @AuditLogRecord(value = "新增参数配置", module = "系统管理")
    @SaCheckPermission("sys:param:insert")
    public ResponseEntity<Void> saveData(@RequestBody SysParam param) throws BaseException {
        paramService.insert(param);
        return ResponseEntity.ok();
    }

    @Operation(summary = "修改参数数据", description = "更新")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "修改的数据(未变动的数据也传)",
            content = @Content(schema = @Schema(implementation = SysParam.class)))
    @PutMapping("/data")
    @CacheEvict(value = "param", key = "#param.paramKey")
    @AuditLogRecord(value = "修改参数配置", module = "系统管理")
    @SaCheckPermission("sys:param:update")
    public ResponseEntity<Void> editData(@RequestBody SysParam param) throws BaseException {
        paramService.edit(param);
        return ResponseEntity.ok();
    }

    @GetMapping("/getParamValue/{key}")
    @Operation(summary = "测试获取参数值", description = "getParamValue")
    public ResponseEntity<String> getParamValue(@PathVariable String key) {
        return ResponseEntity.ok(paramService.getParamValue(key));
    }
}

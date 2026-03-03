package cn.ac.iscas.biz.system.controller;

import cn.ac.iscas.biz.system.aop.AuditLogRecord;
import cn.ac.iscas.biz.system.model.SysDictType;
import cn.ac.iscas.biz.system.service.SysDictTypeService;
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
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author lirenshen
 * @version 1.0
 * @date 2021/2/25 16:15
 */
@SuppressWarnings({"unused"})
@ApiV1RestController
@RequestMapping("/dict-type")
@Tag(name = "字典管理")
@RequiredArgsConstructor
@SaCheckLogin
public class DictTypeController {
    private final SysDictTypeService dictTypeService;

    @Operation(summary = "获取字典表头")
    @GetMapping(value = "/getHeader", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:dict:search")
    public TableHeaderResponse getTableHeaderWithOption() throws BaseException {
        return dictTypeService.getHeader();
    }

    @Operation(summary = "查询表格数据", description = "不带表头")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "查询条件",
            content = @Content(schema = @Schema(implementation = TableSearchRequest.class)))
    @PostMapping(value = "/getData", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:dict:search")
    public TableResponse<SysDictType> getData(@RequestBody TableSearchRequest request)
            throws ValidDataException {
        TableResponseData<SysDictType> dictTypes = dictTypeService.getData(request);
        TableResponse<SysDictType> tableResponse = new TableResponse<>();
        tableResponse.setValue(dictTypes);
        return tableResponse;
    }

    @Operation(summary = "删除字典数据", description = "根据主键删除数据",
    requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(type = "array", example = "[1,2,3]", implementation = Integer.class)
            )
    ))
    @PostMapping(value="/del", consumes = MediaType.APPLICATION_JSON_VALUE)
    @AuditLogRecord(value = "删除字典", module = "系统管理")
    @SaCheckPermission("sys:dict:del")
    public ResponseEntity<Void> deleteData(@RequestBody List<Integer> ids) {
        dictTypeService.deleteByIds(ids);
        return ResponseEntity.ok();
    }

    @Operation(summary = "新增字典数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "新增的数据",
            content = @Content(schema = @Schema(implementation = SysDictType.class)))
    @PostMapping("/data")
    @AuditLogRecord(value = "新增字典", module = "系统管理")
    @SaCheckPermission("sys:dict:insert")
    public ResponseEntity<Void> saveData(@RequestBody SysDictType dictType) throws BaseException {
        dictTypeService.saveData(dictType);
        return ResponseEntity.ok();
    }

    @Operation(summary = "修改字典数据", description = "更新")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "修改的数据",
            content = @Content(schema = @Schema(implementation = SysDictType.class)))
    @PutMapping("/data")
    @AuditLogRecord(value = "修改字典", module = "系统管理")
    @SaCheckPermission("sys:dict:update")
    public ResponseEntity<Void> editData(@RequestBody SysDictType dictType) throws BaseException {
        dictTypeService.editData(dictType);
        return ResponseEntity.ok();
    }
}

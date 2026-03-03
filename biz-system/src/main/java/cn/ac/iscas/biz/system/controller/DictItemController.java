package cn.ac.iscas.biz.system.controller;

import cn.ac.iscas.biz.system.aop.AuditLogRecord;
import cn.ac.iscas.biz.system.model.SysDictItem;
import cn.ac.iscas.biz.system.service.SysDictItemService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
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
 * @date 2021/3/1 16:51
 */
@SuppressWarnings({"unused"})
@RestController
@RequestMapping("/dict-item")
@Tag(name = "字典数据项管理")
@RequiredArgsConstructor
@SaCheckLogin
public class DictItemController {
    private final SysDictItemService dictItemService;

    @Operation(summary = "获取表头")
    @GetMapping(value = "/getHeader", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:dict-item:search")
    public TableHeaderResponse getHeader() throws BaseException {
        return dictItemService.getHeader();
    }

    @Operation(summary = "查询表格数据", description = "不带表头")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "查询条件",
            content = @Content(schema = @Schema(implementation = TableSearchRequest.class)))
    @PostMapping(value = "/getData", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:dict-item:search")
    public TableResponse<SysDictItem> getData(@RequestBody TableSearchRequest request,
                                              @Parameter(name = "dictType", description = "字典类型") @RequestParam String dictType)
            throws ValidDataException {
        TableResponseData<SysDictItem> tableResponseData = dictItemService.getData(request, dictType);
        TableResponse<SysDictItem> res = new TableResponse<>();
        res.setValue(tableResponseData);
        return res;
    }

    @Operation(summary = "删除字典类型数据", description = "根据主键删除数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "id的集合",
            content = @Content(examples = @ExampleObject(value = "[123, 124]")))
    @PostMapping("/del")
    @AuditLogRecord(value = "删除字典数据项", module = "系统管理")
    @SaCheckPermission("sys:dict-item:del")
    public ResponseEntity<Void> deleteData(@RequestBody List<Integer> ids) {
        dictItemService.deleteData(ids);
        return ResponseEntity.ok();
    }

    @Operation(summary = "新增")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "新增的数据",
            content = @Content(schema = @Schema(implementation = SysDictItem.class)))
    @PostMapping("/data")
    @AuditLogRecord(value = "新增字典数据项", module = "系统管理")
    @SaCheckPermission("sys:dict-item:insert")
    public ResponseEntity<Void> saveData(@RequestBody SysDictItem dictItem) throws BaseException {
        dictItemService.add(dictItem);
        return ResponseEntity.ok();
    }

    @Operation(summary = "修改")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "修改的数据",
            content = @Content(schema = @Schema(implementation = SysDictItem.class)))
    @PutMapping("/data")
    @CacheEvict(value = "dict", key = "#dictItem.dictDataType")
    @AuditLogRecord(value = "修改字典数据项", module = "系统管理")
    @SaCheckPermission("sys:dict-item:update")
    public ResponseEntity<Void> editData(@RequestBody SysDictItem dictItem) throws BaseException {
        dictItemService.edit(dictItem);
        return ResponseEntity.ok();
    }

    @GetMapping("/getDictItem/{dictType}")
    @Operation(summary = "测试获取字典")
    public ResponseEntity<List<SysDictItem>> getDictItem(@PathVariable String dictType) {
        return ResponseEntity.ok(dictItemService.getDictItem(dictType));
    }
}

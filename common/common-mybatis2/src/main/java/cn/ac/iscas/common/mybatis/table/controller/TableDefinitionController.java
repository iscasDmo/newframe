package cn.ac.iscas.common.mybatis.table.controller;


import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.HeaderException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 表格处理控制器
 *
 * @author zhuquanwen
 * @date 2018/7/16 22:38
 */
@SuppressWarnings({"unused", "rawtypes"})
@RestController
@RequestMapping("/table")
public class TableDefinitionController {

    @Autowired
    private TableDefinitionService tableDefinitionService;

    @GetMapping(value = "/{tableIdentity}/header", produces = {MediaType.APPLICATION_JSON_VALUE})
    public TableHeaderResponse getTableHeader(@PathVariable String tableIdentity,
                                              @RequestParam(required = false, defaultValue = "false") Boolean autoConvertSelectUrl) throws BaseException {
        List<TableInfo> tableInfos = TableInfoHelper.getTableInfos();
        Optional<TableInfo> tableInfoOptional = tableInfos.stream().filter(tableInfo ->
                tableInfo.getTableName().equalsIgnoreCase(tableIdentity)).findFirst();
        if (tableInfoOptional.isPresent()) {
            return tableDefinitionService.getTableHeader(tableInfoOptional.get().getEntityType(), autoConvertSelectUrl);
        }
        return tableDefinitionService.getTableHeader(tableIdentity, autoConvertSelectUrl);
    }

    @PostMapping(value = "/{tableIdentity}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public TableResponse getData(@PathVariable String tableIdentity, @RequestBody TableSearchRequest request,
                                 @RequestParam(required = false, defaultValue = "false") Boolean noneEntity) throws ValidDataException {
        List<TableInfo> tableInfos = TableInfoHelper.getTableInfos();
        Optional<TableInfo> tableInfoOptional = tableInfos.stream().filter(tableInfo ->
                tableInfo.getTableName().equalsIgnoreCase(tableIdentity)).findFirst();
        if (tableInfoOptional.isPresent()) {
            return tableDefinitionService.getData(tableInfoOptional.get().getEntityType(), request, null, null);
        }
        return tableDefinitionService.getData(tableIdentity, request, null, null);
    }

    @DeleteMapping(value = "/{tableIdentity}/{primaryKey}")
    public ResponseEntity<Void> deleteData(@PathVariable String tableIdentity, @PathVariable Serializable primaryKey) throws ValidDataException {
        return tableDefinitionService.deleteData(tableIdentity, primaryKey);
    }

    @PostMapping(value = "/{tableIdentity}/del")
    public ResponseEntity<Void> batchDeleteData(@PathVariable String tableIdentity, @RequestBody List<Serializable> ids) throws ValidDataException {
        return tableDefinitionService.batchDeleteData(tableIdentity, ids);
    }

    @PostMapping(value = "/{tableIdentity}/saveOrUpdate")
    public ResponseEntity saveData(@PathVariable String tableIdentity, @RequestBody Map<String, Object> data)
            throws ValidDataException {
        return tableDefinitionService.saveOrUpdateData(tableIdentity, data);
    }
}

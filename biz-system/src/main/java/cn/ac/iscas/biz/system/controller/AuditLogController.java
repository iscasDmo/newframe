package cn.ac.iscas.biz.system.controller;

import cn.ac.iscas.biz.system.model.AuditLog;
import cn.ac.iscas.biz.system.service.AuditLogService;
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
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/3/3 15:21
 */
@ApiV1RestController
@RequiredArgsConstructor
@RequestMapping("/auditLogs")
@Tag(name = "审计日志管理")
@SaCheckLogin
public class AuditLogController {
    private final AuditLogService auditLogService;

    @Operation(summary = "获取表头")
    @GetMapping(value = "/getHeader", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:audit-log:search")
    public TableHeaderResponse getHeader() throws BaseException {
        return auditLogService.getHeader();
    }

    @Operation(summary = "查询日志数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "查询条件",
            content = @Content(schema = @Schema(implementation = TableSearchRequest.class)))
    @PostMapping(value = "/getData", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:audit-log:search")
    public TableResponse<AuditLog> getData(@RequestBody TableSearchRequest request,
                                           @Parameter(name = "time", description = "格式为2026_05这样") @RequestParam String time) throws ValidDataException {
        TableResponseData<AuditLog> auditLogs = auditLogService.searchData(request, time);
        TableResponse<AuditLog> tableResponse = new TableResponse<>();
        tableResponse.setValue(auditLogs);
        return tableResponse;
    }
}

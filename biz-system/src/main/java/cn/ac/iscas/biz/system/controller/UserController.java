package cn.ac.iscas.biz.system.controller;

import cn.ac.iscas.biz.system.model.SysRole;
import cn.ac.iscas.biz.system.model.SysUser;
import cn.ac.iscas.biz.system.service.SysUserService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.*;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

/**
 * 用户管理
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2026/2/10
 */
@ApiV1RestController
@RequiredArgsConstructor
@RequestMapping("/users")
@Tag(name = "用户管理")
@Validated
@SaCheckLogin
public class UserController {

    private final SysUserService userService;

    @Operation(summary = "获取表头", description = "获取表头")
    @SaCheckPermission(value = "sys:user:search")
    @GetMapping(value = "/header", produces = {MediaType.APPLICATION_JSON_VALUE})
    public TableHeaderResponse getTableHeaderWithOption() throws BaseException {
        return userService.getHeader();
    }

    @Operation(summary = "获取角色下拉列表", description = "获取角色下拉列表")
    @GetMapping(value = "/role-combobox", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission(value = "sys:user:search")
    public ComboboxResponse<SysRole> roleCombobox() {
        List<ComboboxData<SysRole>> roleCombobox = userService.roleCombobox();
        return ComboboxResponse.ok(roleCombobox);
    }

    @Operation(summary = "查询用户数据", description = "查询用户数据，提交TableSearchRequest")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "表格查询条件",
            content = @Content(schema = @Schema(implementation = TableSearchRequest.class)))
    @PostMapping
    @SaCheckPermission(value = "sys:user:search")
    public TableResponse<SysUser> getData(@RequestBody TableSearchRequest request,
                                          @RequestParam(required = false) @Parameter(description = "是否查询已删除数据,当返回deleted为1时表示已删除，操作栏可以显示恢复按钮", in= ParameterIn.QUERY) Boolean withDeleted) throws ValidDataException {
        return userService.search(request, withDeleted);
    }

    @Operation(summary = "新增用户数据", description = "新增用户数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "用户信息",
            content = @Content(schema = @Schema(implementation = SysUser.class)))
    @PostMapping("/data")
    @SaCheckPermission(value = "sys:user:insert")
    public ResponseEntity<Void> saveData(@RequestBody SysUser user) throws BaseException {
        userService.addUser(user);
        return ResponseEntity.ok();
    }

    @Operation(summary = "修改用户数据", description = "修改用户数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "用户信息",
            content = @Content(schema = @Schema(implementation = SysUser.class)))
    @PutMapping("/data")
    @SaCheckPermission(value = "sys:user:update")
    public ResponseEntity<Void> editData(@RequestBody SysUser user) throws BaseException {
        userService.editUser(user);
        return ResponseEntity.ok();
    }

    @Operation(summary = "删除用户数据", description = "根据主键删除数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "删除用户的ID集合",
            content = @Content(mediaType = "application/json", array = @ArraySchema, examples = {@ExampleObject(value = "[123, 124]")
    }))
    @PostMapping("/del")
    @SaCheckPermission(value = "sys:user:del")
    public ResponseEntity<Void> deleteData(@RequestBody List<Serializable> ids) throws ValidDataException {
        userService.batchDelete(ids);
        return ResponseEntity.ok();
    }

    @Operation(summary = "恢复用户数据", description = "恢复用户数据,如果返回数据中deleted=1,则表示可恢复，可以选择此数据恢复")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "用户的ID集合",
            content = @Content(mediaType = "application/json", array = @ArraySchema, examples = {@ExampleObject(value = "[123, 124]")
            }))
    @PostMapping("/restore")
    @SaCheckPermission(value = "sys:user:update")
    public ResponseEntity<Void> restoreData(@RequestBody List<Serializable> ids) {
        userService.restoreDatas(ids);
        return ResponseEntity.ok();
    }

    @Operation(summary = "修改密码", description = "修改密码")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "密码信息",
            content = @Content(schema = @Schema(implementation = ChangePwdDto.class)))
    @PutMapping("/pwd")
    @SaCheckPermission(value = "sys:user:update")
    public ResponseEntity<Void> changePwd(@RequestBody @Valid ChangePwdDto changePwdDto) throws BaseException{
        userService.changePwd(changePwdDto);
        return ResponseEntity.ok();
    }

    @Data
    public static class ChangePwdDto {
        @NotEmpty(message = "{pwd.empty.constraint.message}")
        private String pwd;

        @NotNull(message = "{user.id.empty.constraint.message}")
        private Integer userId;
    }

}

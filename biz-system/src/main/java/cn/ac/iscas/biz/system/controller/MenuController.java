package cn.ac.iscas.biz.system.controller;

import cn.ac.iscas.biz.system.model.SysMenu;
import cn.ac.iscas.biz.system.service.SysMenuService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.tree.TreeResponse;
import cn.ac.iscas.common.template.view.tree.TreeResponseData;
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
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

/**
 * 菜单管理
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2026/2/10
 */
@SuppressWarnings({"unused", "rawtypes", "unchecked"})
@ApiV1RestController
@RequiredArgsConstructor
@RequestMapping("/menus")
@Tag(name = "菜单管理")
@SaCheckLogin
public class MenuController {
    private final SysMenuService menuService;

    @Operation(summary = "获取菜单树", description = "获取菜单树")
    @GetMapping
    @SaCheckPermission("sys:menu:search")
    public TreeResponse<SysMenu> get(@RequestParam(required = false) @Parameter(description = "是否查询已删除数据,当返回deleted为1时表示已删除，可以显示恢复按钮", in= ParameterIn.QUERY) Boolean withDeleted) {
        TreeResponseData<SysMenu> menus = menuService.getMenuTree(withDeleted);
        return TreeResponse.ok(menus);
    }

    @Operation(summary = "获取表头", description = "获取角色表头")
    @GetMapping(value = "/header", produces = {MediaType.APPLICATION_JSON_VALUE})
    @SaCheckPermission("sys:menu:search")
    public TableHeaderResponse getHeader() throws BaseException {
        return menuService.getHeader();
    }

    @Operation(summary = "新增菜单", description = "新增菜单")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "菜单数据",
            content = @Content(schema = @Schema(implementation = SysMenu.class)))
    @PostMapping("/node")
    @SaCheckPermission("sys:menu:insert")
    public ResponseEntity<Void> addNode(@RequestBody SysMenu menu) throws BaseException {
        menuService.addMenu(menu);
        return ResponseEntity.ok();
    }

    @Operation(summary = "修改菜单", description = "修改菜单")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "菜单数据",
            content = @Content(schema = @Schema(implementation = SysMenu.class)))
    @PutMapping("/node")
    @SaCheckPermission("sys:menu:update")
    public ResponseEntity editNode(@RequestBody SysMenu menu) throws BaseException {
        menuService.editMenu(menu);
        return ResponseEntity.ok();
    }

    @Operation(summary = "删除菜单", description = "删除菜单")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "菜单数据",
            content = @Content(examples = @ExampleObject(value = "[123, 124]")))
    @PostMapping("/node/del")
    @SaCheckPermission("sys:menu:del")
    public ResponseEntity<Void> deleteNode(@RequestBody List<Serializable> menuIds) {
        menuService.deleteNode(menuIds);
        return ResponseEntity.ok();
    }

    @Operation(summary = "恢复菜单数据", description = "恢复菜单数据,如果返回数据中deleted=1,则表示可恢复，可以选择此数据恢复")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "菜单的ID集合",
            content = @Content(mediaType = "application/json", array = @ArraySchema, examples = {@ExampleObject(value = "[123, 124]")
            }))
    @PostMapping("/restore")
    @SaCheckPermission("sys:menu:update")
    public ResponseEntity<Void> restoreData(@RequestBody List<Serializable> ids) {
        menuService.restoreDatas(ids);
        return ResponseEntity.ok();
    }


}

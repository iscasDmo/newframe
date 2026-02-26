package cn.ac.iscas.biz.system.controller;

import cn.ac.iscas.biz.system.model.SysMenu;
import cn.ac.iscas.biz.system.model.SysRole;
import cn.ac.iscas.biz.system.service.SysRoleService;
import cn.ac.iscas.common.template.common.ResponseEntity;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponse;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.ac.iscas.common.template.view.tree.TreeResponse;
import cn.ac.iscas.common.template.view.tree.TreeResponseData;
import cn.ac.iscas.common.web.config.apiprefix.ApiV1RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2026/2/10 16:11
 */
@ApiV1RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
@Tag(name = "角色管理")
public class RoleController {
    private final SysRoleService roleService;

    @Operation(summary = "获取表头", description = "获取角色表头")
    @GetMapping(value = "/header", produces = {MediaType.APPLICATION_JSON_VALUE})
    public TableHeaderResponse getHeader() throws BaseException {
        return roleService.getHeader();
    }

    @Operation(summary = "查询角色数据", description = "查询角色数据，提交TableSearchRequest")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "查询条件",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TableSearchRequest.class)))
    @PostMapping
    public TableResponse<SysRole> getData(@RequestBody TableSearchRequest request,
                                          @RequestParam(required = false) @Parameter(description = "是否查询已删除数据,当返回deleted为1时表示已删除，操作栏可以显示恢复按钮", in= ParameterIn.QUERY) Boolean withDeleted) throws ValidDataException {
        return roleService.search(request, withDeleted);
    }

    @Operation(summary = "新增角色数据", description = "插入")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "角色数据",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = SysRole.class)))
    @PostMapping("/data")
//    @Caching(evict = {
//            @CacheEvict(value = "permission", key = "'url_map'"),
//            @CacheEvict(value = "permission", key = "'menus'"),
//            @CacheEvict(value = "permission", key = "'role_map'"),
//            @CacheEvict(value = "permission", key = "'username:*'")
//    })
    public ResponseEntity<Void> saveData(@RequestBody SysRole sysRole) throws BaseException {
        roleService.saveRole(sysRole);
        return ResponseEntity.ok();
    }

    @Operation(summary = "修改角色数据", description = "更新")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "角色数据",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = SysRole.class)))
    @PutMapping("/data")
//    @Caching(evict = {
//            @CacheEvict(value = "permission", key = "'url_map'"),
//            @CacheEvict(value = "permission", key = "'menus'"),
//            @CacheEvict(value = "permission", key = "'role_map'"),
//            @CacheEvict(value = "permission", key = "'username:*'")
//    })
    public ResponseEntity<Void> editData(@RequestBody SysRole sysRole) throws BaseException {
        roleService.editData(sysRole);
        return ResponseEntity.ok();
    }

    @Operation(summary = "删除角色数据", description = "根据主键删除数据")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "id的集合", content = @Content(mediaType = "application/json", examples = {
            @ExampleObject(value = "[123, 124]")
    }))
    @PostMapping("/del")
//    @Caching(evict = {
//            @CacheEvict(value = "permission", key = "'url_map'"),
//            @CacheEvict(value = "permission", key = "'menus'"),
//            @CacheEvict(value = "permission", key = "'role_map'"),
//            @CacheEvict(value = "permission", key = "'username:*'")
//    })
    public ResponseEntity<Void> deleteData(@RequestBody List<Serializable> ids) throws ValidDataException {
        roleService.batchDeleteData(ids);
        return ResponseEntity.ok();
    }

    @Operation(summary = "恢复角色数据", description = "恢复角色数据,如果返回数据中deleted=1,则表示可恢复，可以选择此数据恢复")
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "角色的ID集合",
            content = @Content(mediaType = "application/json", array = @ArraySchema, examples = {@ExampleObject(value = "[123, 124]")
            }))
    @PostMapping("/restore")
    public ResponseEntity<Void> restoreData(@RequestBody List<Serializable> ids) {
        roleService.restoreDatas(ids);
        return ResponseEntity.ok();
    }

    @Operation(summary = "获取角色对应的菜单权限", description = "获取角色对应的菜单权限")
    @Parameters(
            {
                    @Parameter(name = "roleId", description = "角色id", required = true)
            }
    )
    @GetMapping("/menus")
    public TreeResponse<SysMenu> getMenus(Integer roleId) {
        TreeResponseData<SysMenu>  treeResponseData = roleService.getMenuTree(roleId);
        return TreeResponse.ok(treeResponseData);
    }

    @Operation(summary = "修改角色的菜单权限", description = "修改角色的菜单权限")
    @Parameters(
            {
                    @Parameter(name = "roleId", description = "角色id", required = true)
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "修改的树结构值",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TreeResponseData.class)))
    @PutMapping("/menus")
//    @Caching(evict = {
//            @CacheEvict(value = "permission", key = "'url_map'"),
//            @CacheEvict(value = "permission", key = "'menus'"),
//            @CacheEvict(value = "permission", key = "'role_map'"),
//            @CacheEvict(value = "permission", key = "'username:*'")
//    })
    public ResponseEntity<Void> updateMenus(@RequestBody TreeResponseData<SysMenu> treeResponseData, Integer roleId) {
        roleService.updateMenus(treeResponseData, roleId);
        return ResponseEntity.ok();
    }



//    @Operation(summary = "获取角色的菜单树", description = "获取角色的菜单树")
//    @Parameters(
//            {
//                    @Parameter(name = "roleId", description = "角色id", required = true)
//            }
//    )
//    @GetMapping("/menu/tree")
//    public ResponseEntity getMenuTree(@NotNull(message = "roleId不能为空") Integer roleId) {
//        return getResponse().setValue(roleService.getMenuTree(roleId));
//    }
//
//


//
//    @Operation(summary = "修改角色对应的操作权限", description = "修改角色对应的操作权限")
//    @Parameters(
//            {
//                    @Parameter(name = "roleId", description = "角色id", required = true)
//            }
//    )
//    @io.swagger.v3.oas.annotations.parameters.RequestBody(required = true, description = "操作权限", content = @Content(mediaType = "application/json",
//            array = @ArraySchema(schema = @Schema(implementation = Opration.class))))
//    @PutMapping("/opration")
//    @Caching(evict = {
//            @CacheEvict(value = "permission", key = "'url_map'"),
//            @CacheEvict(value = "permission", key = "'menus'"),
//            @CacheEvict(value = "permission", key = "'role_map'"),
//            @CacheEvict(value = "permission", key = "'username:*'")
//    })
//    public ResponseEntity editOpration(@RequestBody List<Opration> oprations, @RequestParam @NotNull(message = "{role.id.null.constraint.message}") Integer roleId) {
//        roleService.editOpration(oprations, roleId);
//        return getResponse();
//    }


}

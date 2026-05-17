package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.framework.web.service.TokenService;
import com.ruoyi.system.domain.SysUserRole;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/role"})
@RestController
/* loaded from: SysRoleController.class */
public class SysRoleController extends BaseController {
    @Autowired
    private ISysRoleService roleService;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private SysPermissionService permissionService;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private ISysDeptService deptService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:role:list')")
    public TableDataInfo list(SysRole role) {
        startPage();
        return getDataTable(this.roleService.selectRoleList(role));
    }

    @Log(title = "角色管理", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('system:role:export')")
    public void export(HttpServletResponse response, SysRole role) {
        new ExcelUtil<>(SysRole.class).exportExcel(response, this.roleService.selectRoleList(role), "角色数据");
    }

    @GetMapping({"/{roleId}"})
    @PreAuthorize("@ss.hasPermi('system:role:query')")
    public AjaxResult getInfo(@PathVariable Long roleId) {
        this.roleService.checkRoleDataScope(roleId);
        return success(this.roleService.selectRoleById(roleId));
    }

    @Log(title = "角色管理", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:role:add')")
    public AjaxResult add(@Validated @RequestBody SysRole role) {
        if ("1".equals(this.roleService.checkRoleNameUnique(role))) {
            return error("新增角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }
        role.setCreateBy(getUsername());
        return toAjax(this.roleService.insertRole(role));
    }

    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    public AjaxResult edit(@Validated @RequestBody SysRole role) {
        this.roleService.checkRoleAllowed(role);
        this.roleService.checkRoleDataScope(role.getRoleId());
        if ("1".equals(this.roleService.checkRoleNameUnique(role))) {
            return error("修改角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }
        role.setUpdateBy(getUsername());
        if (this.roleService.updateRole(role) <= 0) {
            return error("修改角色'" + role.getRoleName() + "'失败，请联系管理员");
        }
        LoginUser loginUser = getLoginUser();
        if (StringUtils.isNotNull(loginUser.getUser()) && !loginUser.getUser().isAdmin()) {
            loginUser.setPermissions(this.permissionService.getMenuPermission(loginUser.getUser()));
            loginUser.setUser(this.userService.selectUserByUserName(loginUser.getUser().getUserName()));
            this.tokenService.setLoginUser(loginUser);
        }
        return success();
    }

    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping({"/dataScope"})
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    public AjaxResult dataScope(@RequestBody SysRole role) {
        this.roleService.checkRoleAllowed(role);
        this.roleService.checkRoleDataScope(role.getRoleId());
        return toAjax(this.roleService.authDataScope(role));
    }

    @Log(title = "角色管理", businessType = BusinessType.UPDATE)
    @PutMapping({"/changeStatus"})
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    public AjaxResult changeStatus(@RequestBody SysRole role) {
        this.roleService.checkRoleAllowed(role);
        this.roleService.checkRoleDataScope(role.getRoleId());
        role.setUpdateBy(getUsername());
        return toAjax(this.roleService.updateRoleStatus(role));
    }

    @Log(title = "角色管理", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{roleIds}"})
    @PreAuthorize("@ss.hasPermi('system:role:remove')")
    public AjaxResult remove(@PathVariable Long[] roleIds) {
        return toAjax(this.roleService.deleteRoleByIds(roleIds));
    }

    @GetMapping({"/optionselect"})
    @PreAuthorize("@ss.hasPermi('system:role:query')")
    public AjaxResult optionselect() {
        return success(this.roleService.selectRoleAll());
    }

    @GetMapping({"/authUser/allocatedList"})
    @PreAuthorize("@ss.hasPermi('system:role:list')")
    public TableDataInfo allocatedList(SysUser user) {
        startPage();
        return getDataTable(this.userService.selectAllocatedList(user));
    }

    @GetMapping({"/authUser/unallocatedList"})
    @PreAuthorize("@ss.hasPermi('system:role:list')")
    public TableDataInfo unallocatedList(SysUser user) {
        startPage();
        return getDataTable(this.userService.selectUnallocatedList(user));
    }

    @Log(title = "角色管理", businessType = BusinessType.GRANT)
    @PutMapping({"/authUser/cancel"})
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    public AjaxResult cancelAuthUser(@RequestBody SysUserRole userRole) {
        return toAjax(this.roleService.deleteAuthUser(userRole));
    }

    @Log(title = "角色管理", businessType = BusinessType.GRANT)
    @PutMapping({"/authUser/cancelAll"})
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    public AjaxResult cancelAuthUserAll(Long roleId, Long[] userIds) {
        return toAjax(this.roleService.deleteAuthUsers(roleId, userIds));
    }

    @Log(title = "角色管理", businessType = BusinessType.GRANT)
    @PutMapping({"/authUser/selectAll"})
    @PreAuthorize("@ss.hasPermi('system:role:edit')")
    public AjaxResult selectAuthUserAll(Long roleId, Long[] userIds) {
        this.roleService.checkRoleDataScope(roleId);
        return toAjax(this.roleService.insertAuthUsers(roleId, userIds));
    }

    @GetMapping({"/deptTree/{roleId}"})
    @PreAuthorize("@ss.hasPermi('system:role:query')")
    public AjaxResult deptTree(@PathVariable("roleId") Long roleId) {
        AjaxResult ajax = AjaxResult.success();
        ajax.put("checkedKeys", this.deptService.selectDeptListByRoleId(roleId));
        ajax.put("depts", this.deptService.selectDeptTreeList(new SysDept()));
        return ajax;
    }
}

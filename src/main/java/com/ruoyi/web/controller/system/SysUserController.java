package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysPostService;
import com.ruoyi.system.service.ISysRoleService;
import com.ruoyi.system.service.ISysUserService;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.ArrayUtils;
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
import org.springframework.web.multipart.MultipartFile;

@RequestMapping({"/system/user"})
@RestController
/* loaded from: SysUserController.class */
public class SysUserController extends BaseController {
    @Autowired
    private ISysUserService userService;
    @Autowired
    private ISysRoleService roleService;
    @Autowired
    private ISysDeptService deptService;
    @Autowired
    private ISysPostService postService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    public TableDataInfo list(SysUser user) {
        startPage();
        List<SysUser> list = this.userService.selectUserList(user);
        for (SysUser sysUser : list) {
            sysUser.setRoles(this.roleService.selectRolesByUserId(sysUser.getUserId()));
        }
        return getDataTable(list);
    }

    @Log(title = "用户管理", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('system:user:export')")
    public void export(HttpServletResponse response, SysUser user) {
        new ExcelUtil<>(SysUser.class).exportExcel(response, this.userService.selectUserList(user), "用户数据");
    }

    @Log(title = "用户管理", businessType = BusinessType.IMPORT)
    @PostMapping({"/importData"})
    @PreAuthorize("@ss.hasPermi('system:user:import')")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        return success(this.userService.importUser(new ExcelUtil<>(SysUser.class).importExcel(file.getInputStream()), Boolean.valueOf(updateSupport), getUsername()));
    }

    @PostMapping({"/importTemplate"})
    public void importTemplate(HttpServletResponse response) {
        new ExcelUtil<>(SysUser.class).importTemplateExcel(response, "用户数据");
    }

    @GetMapping({"/", "/{userId}"})
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    public AjaxResult getInfo(@PathVariable(value = "userId", required = false) Long userId) {
        this.userService.checkUserDataScope(userId);
        AjaxResult ajax = AjaxResult.success();
        List<SysRole> roles = this.roleService.selectRoleAll();
        ajax.put("roles", SysUser.isAdmin(userId) ? roles : roles.stream().filter(r -> {
            return !r.isAdmin();
        }).collect(Collectors.toList()));
        ajax.put("posts", this.postService.selectPostAll());
        if (StringUtils.isNotNull(userId)) {
            SysUser sysUser = this.userService.selectUserById(userId);
            ajax.put("data", sysUser);
            ajax.put("postIds", this.postService.selectPostListByUserId(userId));
            ajax.put("roleIds", sysUser.getRoles().stream().map((v0) -> {
                return v0.getRoleId();
            }).collect(Collectors.toList()));
        }
        return ajax;
    }

    @Log(title = "用户管理", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:user:add')")
    public AjaxResult add(@Validated @RequestBody SysUser user) {
        if ("1".equals(this.userService.checkUserNameUnique(user))) {
            return error("新增用户'" + user.getUserName() + "'失败，登录账号已存在");
        }
        if (StringUtils.isNotEmpty(user.getPhonenumber()) && "1".equals(this.userService.checkPhoneUnique(user))) {
            return error("新增用户'" + user.getUserName() + "'失败，手机号码已存在");
        }
        if (StringUtils.isNotEmpty(user.getEmail()) && "1".equals(this.userService.checkEmailUnique(user))) {
            return error("新增用户'" + user.getUserName() + "'失败，邮箱账号已存在");
        }
        user.setCreateBy(getUsername());
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        if (StringUtils.isEmpty(user.getNickName())) {
            // nickname为空设置成跟uername一样
            user.setNickName(user.getUserName());
        }
        return toAjax(this.userService.insertUser(user));
    }

    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    public AjaxResult edit(@Validated @RequestBody SysUser user) {
        this.userService.checkUserAllowed(user);
        this.userService.checkUserDataScope(user.getUserId());
        if ("1".equals(this.userService.checkUserNameUnique(user))) {
            return error("修改用户'" + user.getUserName() + "'失败，登录账号已存在");
        }
        if (StringUtils.isNotEmpty(user.getPhonenumber()) && "1".equals(this.userService.checkPhoneUnique(user))) {
            return error("修改用户'" + user.getUserName() + "'失败，手机号码已存在");
        }
        if (StringUtils.isNotEmpty(user.getEmail()) && "1".equals(this.userService.checkEmailUnique(user))) {
            return error("修改用户'" + user.getUserName() + "'失败，邮箱账号已存在");
        }
        user.setUpdateBy(getUsername());
        return toAjax(this.userService.updateUser(user));
    }

    @Log(title = "用户管理", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{userIds}"})
    @PreAuthorize("@ss.hasPermi('system:user:remove')")
    public AjaxResult remove(@PathVariable Long[] userIds) {
        if (ArrayUtils.contains(userIds, getUserId())) {
            return error("当前用户不能删除");
        }
        return toAjax(this.userService.deleteUserByIds(userIds));
    }

    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping({"/resetPwd"})
    @PreAuthorize("@ss.hasPermi('system:user:resetPwd')")
    public AjaxResult resetPwd(@RequestBody SysUser user) {
        this.userService.checkUserAllowed(user);
        this.userService.checkUserDataScope(user.getUserId());
        user.setPassword(SecurityUtils.encryptPassword(user.getPassword()));
        user.setUpdateBy(getUsername());
        return toAjax(this.userService.resetPwd(user));
    }

    @Log(title = "用户管理", businessType = BusinessType.UPDATE)
    @PutMapping({"/changeStatus"})
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    public AjaxResult changeStatus(@RequestBody SysUser user) {
        this.userService.checkUserAllowed(user);
        this.userService.checkUserDataScope(user.getUserId());
        user.setUpdateBy(getUsername());
        return toAjax(this.userService.updateUserStatus(user));
    }

    @GetMapping({"/authRole/{userId}"})
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    public AjaxResult authRole(@PathVariable("userId") Long userId) {
        AjaxResult ajax = AjaxResult.success();
        SysUser user = this.userService.selectUserById(userId);
        List<SysRole> roles = this.roleService.selectRolesByUserId(userId);
        ajax.put("user", user);
        ajax.put("roles", SysUser.isAdmin(userId) ? roles : roles.stream().filter(r -> {
            return !r.isAdmin();
        }).collect(Collectors.toList()));
        return ajax;
    }

    @Log(title = "用户管理", businessType = BusinessType.GRANT)
    @PutMapping({"/authRole"})
    @PreAuthorize("@ss.hasPermi('system:user:edit')")
    public AjaxResult insertAuthRole(Long userId, Long[] roleIds) {
        this.userService.checkUserDataScope(userId);
        this.userService.insertUserAuth(userId, roleIds);
        return success();
    }

    @GetMapping({"/deptTree"})
    @PreAuthorize("@ss.hasPermi('system:user:list')")
    public AjaxResult deptTree(SysDept dept) {
        return success(this.deptService.selectDeptTreeList(dept));
    }
}

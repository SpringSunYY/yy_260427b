package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.service.ISysMenuService;
import java.util.List;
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

@RequestMapping({"/system/menu"})
@RestController
/* loaded from: SysMenuController.class */
public class SysMenuController extends BaseController {
    @Autowired
    private ISysMenuService menuService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:menu:list')")
    public AjaxResult list(SysMenu menu) {
        return success(this.menuService.selectMenuList(menu, getUserId()));
    }

    @GetMapping({"/{menuId}"})
    @PreAuthorize("@ss.hasPermi('system:menu:query')")
    public AjaxResult getInfo(@PathVariable Long menuId) {
        return success(this.menuService.selectMenuById(menuId));
    }

    @GetMapping({"/treeselect"})
    public AjaxResult treeselect(SysMenu menu) {
        return success(this.menuService.buildMenuTreeSelect(this.menuService.selectMenuList(menu, getUserId())));
    }

    @GetMapping({"/roleMenuTreeselect/{roleId}"})
    public AjaxResult roleMenuTreeselect(@PathVariable("roleId") Long roleId) {
        List<SysMenu> menus = this.menuService.selectMenuList(getUserId());
        AjaxResult ajax = AjaxResult.success();
        ajax.put("checkedKeys", this.menuService.selectMenuListByRoleId(roleId));
        ajax.put("menus", this.menuService.buildMenuTreeSelect(menus));
        return ajax;
    }

    @Log(title = "菜单管理", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:menu:add')")
    public AjaxResult add(@Validated @RequestBody SysMenu menu) {
        if ("1".equals(this.menuService.checkMenuNameUnique(menu))) {
            return error("新增菜单'" + menu.getMenuName() + "'失败，菜单名称已存在");
        }
        if ("0".equals(menu.getIsFrame()) && !StringUtils.ishttp(menu.getPath())) {
            return error("新增菜单'" + menu.getMenuName() + "'失败，地址必须以http(s)://开头");
        }
        menu.setCreateBy(getUsername());
        return toAjax(this.menuService.insertMenu(menu));
    }

    @Log(title = "菜单管理", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:menu:edit')")
    public AjaxResult edit(@Validated @RequestBody SysMenu menu) {
        if ("1".equals(this.menuService.checkMenuNameUnique(menu))) {
            return error("修改菜单'" + menu.getMenuName() + "'失败，菜单名称已存在");
        }
        if ("0".equals(menu.getIsFrame()) && !StringUtils.ishttp(menu.getPath())) {
            return error("修改菜单'" + menu.getMenuName() + "'失败，地址必须以http(s)://开头");
        }
        if (menu.getMenuId().equals(menu.getParentId())) {
            return error("修改菜单'" + menu.getMenuName() + "'失败，上级菜单不能选择自己");
        }
        menu.setUpdateBy(getUsername());
        return toAjax(this.menuService.updateMenu(menu));
    }

    @Log(title = "菜单管理", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{menuId}"})
    @PreAuthorize("@ss.hasPermi('system:menu:remove')")
    public AjaxResult remove(@PathVariable("menuId") Long menuId) {
        if (this.menuService.hasChildByMenuId(menuId)) {
            return warn("存在子菜单,不允许删除");
        }
        if (this.menuService.checkMenuExistRole(menuId)) {
            return warn("菜单已分配,不允许删除");
        }
        return toAjax(this.menuService.deleteMenuById(menuId));
    }
}

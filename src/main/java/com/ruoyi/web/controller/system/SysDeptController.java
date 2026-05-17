package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.service.ISysDeptService;
import java.util.List;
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

@RequestMapping({"/system/dept"})
@RestController
/* loaded from: SysDeptController.class */
public class SysDeptController extends BaseController {
    @Autowired
    private ISysDeptService deptService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    public AjaxResult list(SysDept dept) {
        return success(this.deptService.selectDeptList(dept));
    }

    @GetMapping({"/list/exclude/{deptId}"})
    @PreAuthorize("@ss.hasPermi('system:dept:list')")
    public AjaxResult excludeChild(@PathVariable(value = "deptId", required = false) Long deptId) {
        List<SysDept> depts = this.deptService.selectDeptList(new SysDept());
        depts.removeIf(d -> {
            return ((long) d.getDeptId().intValue()) == deptId.longValue() || ArrayUtils.contains(StringUtils.split(d.getAncestors(), ","), new StringBuilder().append(deptId).append("").toString());
        });
        return success(depts);
    }

    @GetMapping({"/{deptId}"})
    @PreAuthorize("@ss.hasPermi('system:dept:query')")
    public AjaxResult getInfo(@PathVariable Long deptId) {
        this.deptService.checkDeptDataScope(deptId);
        return success(this.deptService.selectDeptById(deptId));
    }

    @Log(title = "部门管理", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:dept:add')")
    public AjaxResult add(@Validated @RequestBody SysDept dept) {
        if ("1".equals(this.deptService.checkDeptNameUnique(dept))) {
            return error("新增部门'" + dept.getDeptName() + "'失败，部门名称已存在");
        }
        dept.setCreateBy(getUsername());
        return toAjax(this.deptService.insertDept(dept));
    }

    @Log(title = "部门管理", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:dept:edit')")
    public AjaxResult edit(@Validated @RequestBody SysDept dept) {
        Long deptId = dept.getDeptId();
        this.deptService.checkDeptDataScope(deptId);
        if ("1".equals(this.deptService.checkDeptNameUnique(dept))) {
            return error("修改部门'" + dept.getDeptName() + "'失败，部门名称已存在");
        }
        if (dept.getParentId().equals(deptId)) {
            return error("修改部门'" + dept.getDeptName() + "'失败，上级部门不能是自己");
        }
        if (StringUtils.equals("1", dept.getStatus()) && this.deptService.selectNormalChildrenDeptById(deptId) > 0) {
            return error("该部门包含未停用的子部门！");
        }
        dept.setUpdateBy(getUsername());
        return toAjax(this.deptService.updateDept(dept));
    }

    @Log(title = "部门管理", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{deptId}"})
    @PreAuthorize("@ss.hasPermi('system:dept:remove')")
    public AjaxResult remove(@PathVariable Long deptId) {
        if (this.deptService.hasChildByDeptId(deptId)) {
            return warn("存在下级部门,不允许删除");
        }
        if (this.deptService.checkDeptExistUser(deptId)) {
            return warn("部门存在用户,不允许删除");
        }
        this.deptService.checkDeptDataScope(deptId);
        return toAjax(this.deptService.deleteDeptById(deptId));
    }
}

package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDictType;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ISysDictTypeService;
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

@RequestMapping({"/system/dict/type"})
@RestController
/* loaded from: SysDictTypeController.class */
public class SysDictTypeController extends BaseController {
    @Autowired
    private ISysDictTypeService dictTypeService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:dict:list')")
    public TableDataInfo list(SysDictType dictType) {
        startPage();
        return getDataTable(this.dictTypeService.selectDictTypeList(dictType));
    }

    @Log(title = "字典类型", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('system:dict:export')")
    public void export(HttpServletResponse response, SysDictType dictType) {
        new ExcelUtil<>(SysDictType.class).exportExcel(response, this.dictTypeService.selectDictTypeList(dictType), "字典类型");
    }

    @GetMapping({"/{dictId}"})
    @PreAuthorize("@ss.hasPermi('system:dict:query')")
    public AjaxResult getInfo(@PathVariable Long dictId) {
        return success(this.dictTypeService.selectDictTypeById(dictId));
    }

    @Log(title = "字典类型", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:dict:add')")
    public AjaxResult add(@Validated @RequestBody SysDictType dict) {
        if ("1".equals(this.dictTypeService.checkDictTypeUnique(dict))) {
            return error("新增字典'" + dict.getDictName() + "'失败，字典类型已存在");
        }
        dict.setCreateBy(getUsername());
        return toAjax(this.dictTypeService.insertDictType(dict));
    }

    @Log(title = "字典类型", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:dict:edit')")
    public AjaxResult edit(@Validated @RequestBody SysDictType dict) {
        if ("1".equals(this.dictTypeService.checkDictTypeUnique(dict))) {
            return error("修改字典'" + dict.getDictName() + "'失败，字典类型已存在");
        }
        dict.setUpdateBy(getUsername());
        return toAjax(this.dictTypeService.updateDictType(dict));
    }

    @Log(title = "字典类型", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{dictIds}"})
    @PreAuthorize("@ss.hasPermi('system:dict:remove')")
    public AjaxResult remove(@PathVariable Long[] dictIds) {
        this.dictTypeService.deleteDictTypeByIds(dictIds);
        return success();
    }

    @Log(title = "字典类型", businessType = BusinessType.CLEAN)
    @DeleteMapping({"/refreshCache"})
    @PreAuthorize("@ss.hasPermi('system:dict:remove')")
    public AjaxResult refreshCache() {
        this.dictTypeService.resetDictCache();
        return success();
    }

    @GetMapping({"/optionselect"})
    public AjaxResult optionselect() {
        return success(this.dictTypeService.selectDictTypeAll());
    }
}

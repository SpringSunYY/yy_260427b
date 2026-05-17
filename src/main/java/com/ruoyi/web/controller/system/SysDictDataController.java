package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.service.ISysDictDataService;
import com.ruoyi.system.service.ISysDictTypeService;
import java.util.ArrayList;
import java.util.List;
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

@RequestMapping({"/system/dict/data"})
@RestController
/* loaded from: SysDictDataController.class */
public class SysDictDataController extends BaseController {
    @Autowired
    private ISysDictDataService dictDataService;
    @Autowired
    private ISysDictTypeService dictTypeService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:dict:list')")
    public TableDataInfo list(SysDictData dictData) {
        startPage();
        return getDataTable(this.dictDataService.selectDictDataList(dictData));
    }

    @Log(title = "字典数据", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('system:dict:export')")
    public void export(HttpServletResponse response, SysDictData dictData) {
        new ExcelUtil<>(SysDictData.class).exportExcel(response, this.dictDataService.selectDictDataList(dictData), "字典数据");
    }

    @GetMapping({"/{dictCode}"})
    @PreAuthorize("@ss.hasPermi('system:dict:query')")
    public AjaxResult getInfo(@PathVariable Long dictCode) {
        return success(this.dictDataService.selectDictDataById(dictCode));
    }

    @GetMapping({"/type/{dictType}"})
    public AjaxResult dictType(@PathVariable String dictType) {
        List<SysDictData> data = this.dictTypeService.selectDictDataByType(dictType);
        if (StringUtils.isNull(data)) {
            data = new ArrayList<>();
        }
        return success(data);
    }

    @Log(title = "字典数据", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:dict:add')")
    public AjaxResult add(@Validated @RequestBody SysDictData dict) {
        dict.setCreateBy(getUsername());
        return toAjax(this.dictDataService.insertDictData(dict));
    }

    @Log(title = "字典数据", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:dict:edit')")
    public AjaxResult edit(@Validated @RequestBody SysDictData dict) {
        dict.setUpdateBy(getUsername());
        return toAjax(this.dictDataService.updateDictData(dict));
    }

    @Log(title = "字典类型", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{dictCodes}"})
    @PreAuthorize("@ss.hasPermi('system:dict:remove')")
    public AjaxResult remove(@PathVariable Long[] dictCodes) {
        this.dictDataService.deleteDictDataByIds(dictCodes);
        return success();
    }
}

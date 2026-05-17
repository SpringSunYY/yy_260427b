package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysConfig;
import com.ruoyi.system.service.ISysConfigService;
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

@RequestMapping({"/system/config"})
@RestController
/* loaded from: SysConfigController.class */
public class SysConfigController extends BaseController {
    @Autowired
    private ISysConfigService configService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:config:list')")
    public TableDataInfo list(SysConfig config) {
        startPage();
        return getDataTable(this.configService.selectConfigList(config));
    }

    @Log(title = "参数管理", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('system:config:export')")
    public void export(HttpServletResponse response, SysConfig config) {
        new ExcelUtil<>(SysConfig.class).exportExcel(response, this.configService.selectConfigList(config), "参数数据");
    }

    @GetMapping({"/{configId}"})
    @PreAuthorize("@ss.hasPermi('system:config:query')")
    public AjaxResult getInfo(@PathVariable Long configId) {
        return success(this.configService.selectConfigById(configId));
    }

    @GetMapping({"/configKey/{configKey}"})
    public AjaxResult getConfigKey(@PathVariable String configKey) {
        return success(this.configService.selectConfigByKey(configKey));
    }

    @Log(title = "参数管理", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:config:add')")
    public AjaxResult add(@Validated @RequestBody SysConfig config) {
        if ("1".equals(this.configService.checkConfigKeyUnique(config))) {
            return error("新增参数'" + config.getConfigName() + "'失败，参数键名已存在");
        }
        config.setCreateBy(getUsername());
        return toAjax(this.configService.insertConfig(config));
    }

    @Log(title = "参数管理", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:config:edit')")
    public AjaxResult edit(@Validated @RequestBody SysConfig config) {
        if ("1".equals(this.configService.checkConfigKeyUnique(config))) {
            return error("修改参数'" + config.getConfigName() + "'失败，参数键名已存在");
        }
        config.setUpdateBy(getUsername());
        return toAjax(this.configService.updateConfig(config));
    }

    @Log(title = "参数管理", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{configIds}"})
    @PreAuthorize("@ss.hasPermi('system:config:remove')")
    public AjaxResult remove(@PathVariable Long[] configIds) {
        this.configService.deleteConfigByIds(configIds);
        return success();
    }

    @Log(title = "参数管理", businessType = BusinessType.CLEAN)
    @DeleteMapping({"/refreshCache"})
    @PreAuthorize("@ss.hasPermi('system:config:remove')")
    public AjaxResult refreshCache() {
        this.configService.resetConfigCache();
        return success();
    }
}

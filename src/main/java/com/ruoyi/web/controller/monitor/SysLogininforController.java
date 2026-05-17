package com.ruoyi.web.controller.monitor;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.SysPasswordService;
import com.ruoyi.system.domain.SysLogininfor;
import com.ruoyi.system.service.ISysLogininforService;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/monitor/logininfor"})
@RestController
/* loaded from: SysLogininforController.class */
public class SysLogininforController extends BaseController {
    @Autowired
    private ISysLogininforService logininforService;
    @Autowired
    private SysPasswordService passwordService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('monitor:logininfor:list')")
    public TableDataInfo list(SysLogininfor logininfor) {
        startPage();
        return getDataTable(this.logininforService.selectLogininforList(logininfor));
    }

    @Log(title = "登录日志", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('monitor:logininfor:export')")
    public void export(HttpServletResponse response, SysLogininfor logininfor) {
        new ExcelUtil<>(SysLogininfor.class).exportExcel(response, this.logininforService.selectLogininforList(logininfor), "登录日志");
    }

    @Log(title = "登录日志", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{infoIds}"})
    @PreAuthorize("@ss.hasPermi('monitor:logininfor:remove')")
    public AjaxResult remove(@PathVariable Long[] infoIds) {
        return toAjax(this.logininforService.deleteLogininforByIds(infoIds));
    }

    @Log(title = "登录日志", businessType = BusinessType.CLEAN)
    @DeleteMapping({"/clean"})
    @PreAuthorize("@ss.hasPermi('monitor:logininfor:remove')")
    public AjaxResult clean() {
        this.logininforService.cleanLogininfor();
        return success();
    }

    @Log(title = "账户解锁", businessType = BusinessType.OTHER)
    @GetMapping({"/unlock/{userName}"})
    @PreAuthorize("@ss.hasPermi('monitor:logininfor:unlock')")
    public AjaxResult unlock(@PathVariable("userName") String userName) {
        this.passwordService.clearLoginRecordCache(userName);
        return success();
    }
}

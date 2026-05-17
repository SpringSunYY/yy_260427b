package com.ruoyi.web.controller.monitor;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysOperLog;
import com.ruoyi.system.service.ISysOperLogService;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/monitor/operlog"})
@RestController
/* loaded from: SysOperlogController.class */
public class SysOperlogController extends BaseController {
    @Autowired
    private ISysOperLogService operLogService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('monitor:operlog:list')")
    public TableDataInfo list(SysOperLog operLog) {
        startPage();
        return getDataTable(this.operLogService.selectOperLogList(operLog));
    }

    @Log(title = "操作日志", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('monitor:operlog:export')")
    public void export(HttpServletResponse response, SysOperLog operLog) {
        new ExcelUtil<>(SysOperLog.class).exportExcel(response, this.operLogService.selectOperLogList(operLog), "操作日志");
    }

    @Log(title = "操作日志", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{operIds}"})
    @PreAuthorize("@ss.hasPermi('monitor:operlog:remove')")
    public AjaxResult remove(@PathVariable Long[] operIds) {
        return toAjax(this.operLogService.deleteOperLogByIds(operIds));
    }

    @Log(title = "操作日志", businessType = BusinessType.CLEAN)
    @DeleteMapping({"/clean"})
    @PreAuthorize("@ss.hasPermi('monitor:operlog:remove')")
    public AjaxResult clean() {
        this.operLogService.cleanOperLog();
        return success();
    }
}

package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SysNotice;
import com.ruoyi.system.service.ISysNoticeService;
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

@RequestMapping({"/system/notice"})
@RestController
/* loaded from: SysNoticeController.class */
public class SysNoticeController extends BaseController {
    @Autowired
    private ISysNoticeService noticeService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:notice:list')")
    public TableDataInfo list(SysNotice notice) {
        startPage();
        return getDataTable(this.noticeService.selectNoticeList(notice));
    }

    @GetMapping({"/{noticeId}"})
    @PreAuthorize("@ss.hasPermi('system:notice:query')")
    public AjaxResult getInfo(@PathVariable Long noticeId) {
        return success(this.noticeService.selectNoticeById(noticeId));
    }

    @Log(title = "通知公告", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:notice:add')")
    public AjaxResult add(@Validated @RequestBody SysNotice notice) {
        notice.setCreateBy(getUsername());
        return toAjax(this.noticeService.insertNotice(notice));
    }

    @Log(title = "通知公告", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:notice:edit')")
    public AjaxResult edit(@Validated @RequestBody SysNotice notice) {
        notice.setUpdateBy(getUsername());
        return toAjax(this.noticeService.updateNotice(notice));
    }

    @Log(title = "通知公告", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{noticeIds}"})
    @PreAuthorize("@ss.hasPermi('system:notice:remove')")
    public AjaxResult remove(@PathVariable Long[] noticeIds) {
        return toAjax(this.noticeService.deleteNoticeByIds(noticeIds));
    }
}

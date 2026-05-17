package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectActivity;
import com.ruoyi.web.service.IPerfectActivityService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/activity"})
@RestController
/* loaded from: PerfectActivityController.class */
public class PerfectActivityController extends BaseController {
    @Autowired
    private IPerfectActivityService iPerfectActivityService;

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String word) {
        List<PerfectActivity> list = this.iPerfectActivityService.perfectMeetingSelect(word);
        return new TableDataInfo(list.stream().skip((long) (pageNum - 1) * pageSize).limit(pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody PerfectActivity perfectActivity) {
        perfectActivity.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectActivity));
        String s = this.iPerfectActivityService.perfectMeetingAdd(perfectActivity);
        if (!"新增成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/getInfo"})
    public R dictGetInfo(@RequestParam("ids") List<String> ids) {
        PerfectActivity list = this.iPerfectActivityService.perfectMeetingGetInfo(ids);
        if (null != list) {
            return R.ok(list);
        }
        return R.fail("未查询到该主题党日信息！");
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody PerfectActivity perfectActivity) {
        perfectActivity.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectActivity));
        String s = this.iPerfectActivityService.perfectMeetingUpdate(perfectActivity);
        if (!"更新成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.iPerfectActivityService, ids);
        String s = this.iPerfectActivityService.perfectMeetingRemove(ids);
        if (!"删除成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }
}

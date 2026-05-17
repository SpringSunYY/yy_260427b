package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectMeeting;
import com.ruoyi.web.service.IPerfectMeetingService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/meeting"})
@RestController
/* loaded from: PerfectMeetingController.class */
public class PerfectMeetingController extends BaseController {
    @Autowired
    private IPerfectMeetingService iPerfectMeetingService;

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String word) {
        List<PerfectMeeting> list = this.iPerfectMeetingService.perfectMeetingSelect(word);
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody PerfectMeeting perfectMeeting) {
        perfectMeeting.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectMeeting));
        String s = this.iPerfectMeetingService.perfectMeetingAdd(perfectMeeting);
        if (!"新增成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/getInfo"})
    public R dictGetInfo(@RequestParam("ids") List<String> ids) {
        PerfectMeeting list = this.iPerfectMeetingService.perfectMeetingGetInfo(ids);
        if (null != list) {
            return R.ok(list);
        }
        return R.ok("未查询到该字典项信息！");
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody PerfectMeeting perfectMeeting) {
        perfectMeeting.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectMeeting));
        String s = this.iPerfectMeetingService.perfectMeetingUpdate(perfectMeeting);
        if (!"更新成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.iPerfectMeetingService, ids);
        String s = this.iPerfectMeetingService.perfectMeetingRemove(ids);
        if (!"删除成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }
}

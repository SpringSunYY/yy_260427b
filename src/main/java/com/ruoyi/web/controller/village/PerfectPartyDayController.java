package com.ruoyi.web.controller.village;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectPartyDay;
import com.ruoyi.web.service.IPerfectPartyDayService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/day"})
@RestController
/* loaded from: PerfectPartyDayController.class */
public class PerfectPartyDayController extends BaseController {

    @Autowired
    private IPerfectPartyDayService iPerfectPartyDayService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String word) {
        List<PerfectPartyDay> list = this.iPerfectPartyDayService.perfectMeetingSelect(word);
        return new TableDataInfo(list.stream().skip((long) (pageNum - 1) * pageSize).limit(pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody PerfectPartyDay perfectPartyDay) {
        perfectPartyDay.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectPartyDay));
        String s = this.iPerfectPartyDayService.perfectMeetingAdd(perfectPartyDay);
        if (!"新增成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/getInfo"})
    public R dictGetInfo(@RequestParam("ids") List<String> ids) {
        PerfectPartyDay list = this.iPerfectPartyDayService.perfectMeetingGetInfo(ids);
        if (null != list) {
            return R.ok(list);
        }
        return R.ok("未查询到该主题党日信息！");
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody PerfectPartyDay perfectPartyDay) {
//        logger.info("收到请求/system/day/update body={}", rawJson);
//        String s = "更新成功";
//        try {
//            PerfectPartyDay perfectPartyDay = objectMapper.readValue(rawJson, PerfectPartyDay.class);
//            perfectPartyDay.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectPartyDay));
//            s = this.iPerfectPartyDayService.perfectMeetingUpdate(perfectPartyDay);
//        } catch (Exception e) {
//            logger.error("update 请求失败", e);
//            s = "更新失败";
//        }
        perfectPartyDay.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectPartyDay));
        String s = this.iPerfectPartyDayService.perfectMeetingUpdate(perfectPartyDay);
        return !"更新成功".equals(s) ? R.fail(s) : R.ok(s);
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.iPerfectPartyDayService, ids);
        String s = this.iPerfectPartyDayService.perfectMeetingRemove(ids);
        if (!"删除成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }
}

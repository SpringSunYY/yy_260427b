package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectPartyDay;
import java.util.List;

/* loaded from: IPerfectPartyDayService.class */
public interface IPerfectPartyDayService extends IService<PerfectPartyDay> {
    List<PerfectPartyDay> perfectMeetingSelect(String str);

    String perfectMeetingAdd(PerfectPartyDay perfectPartyDay);

    PerfectPartyDay perfectMeetingGetInfo(List<String> list);

    String perfectMeetingUpdate(PerfectPartyDay perfectPartyDay);

    String perfectMeetingRemove(List<String> list);
}

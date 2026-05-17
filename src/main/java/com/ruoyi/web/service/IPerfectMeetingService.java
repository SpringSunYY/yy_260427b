package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectMeeting;
import java.util.List;

/* loaded from: IPerfectMeetingService.class */
public interface IPerfectMeetingService extends IService<PerfectMeeting> {
    List<PerfectMeeting> perfectMeetingSelect(String str);

    String perfectMeetingAdd(PerfectMeeting perfectMeeting);

    PerfectMeeting perfectMeetingGetInfo(List<String> list);

    String perfectMeetingUpdate(PerfectMeeting perfectMeeting);

    String perfectMeetingRemove(List<String> list);
}

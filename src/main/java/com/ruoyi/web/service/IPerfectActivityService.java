package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectActivity;
import java.util.List;

/* loaded from: IPerfectActivityService.class */
public interface IPerfectActivityService extends IService<PerfectActivity> {
    List<PerfectActivity> perfectMeetingSelect(String str);

    String perfectMeetingAdd(PerfectActivity perfectActivity);

    PerfectActivity perfectMeetingGetInfo(List<String> list);

    String perfectMeetingUpdate(PerfectActivity perfectActivity);

    String perfectMeetingRemove(List<String> list);
}

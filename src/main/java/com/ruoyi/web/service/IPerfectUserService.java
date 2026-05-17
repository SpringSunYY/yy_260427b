package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectUser;
import java.util.List;

/* loaded from: IPerfectUserService.class */
public interface IPerfectUserService extends IService<PerfectUser> {
    List<PerfectUser> perfectMeetingSelect(String str);

    String perfectMeetingAdd(PerfectUser perfectUser);

    List<PerfectUser> perfectMeetingGetInfo(List<String> list);

    String perfectMeetingUpdate(PerfectUser perfectUser);

    String perfectMeetingRemove(List<String> list);
}

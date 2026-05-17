package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectRole;
import java.util.List;

/* loaded from: IPerfectRoleService.class */
public interface IPerfectRoleService extends IService<PerfectRole> {
    List<PerfectRole> perfectMeetingSelect();

    String perfectMeetingAdd(PerfectRole perfectRole);

    List<PerfectRole> perfectMeetingGetInfo(List<String> list);

    String perfectMeetingUpdate(PerfectRole perfectRole);

    String perfectMeetingRemove(List<String> list);
}

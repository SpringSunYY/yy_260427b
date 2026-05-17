package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectOperate;
import java.util.List;

/* loaded from: IPerfectOperateService.class */
public interface IPerfectOperateService extends IService<PerfectOperate> {
    List<PerfectOperate> perfectMeetingSelect(String str);

    List<PerfectOperate> perfectMeetingAdd(List<PerfectOperate> list);

    List<PerfectOperate> perfectMeetingUpdate(List<PerfectOperate> list);
}

package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectRedAndYellowRoll;

/* loaded from: PerfectRedAndYellowRollService.class */
public interface PerfectRedAndYellowRollService extends IService<PerfectRedAndYellowRoll> {
    Page listByKeyWord(String str, Page page);

    Page listByType(String str, Page page);
}

package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectThreeWorkOpen;

/* loaded from: PerfectThreeWorkOpenService.class */
public interface PerfectThreeWorkOpenService extends IService<PerfectThreeWorkOpen> {
    Page listByKeyWord(String str, Page page);

    Page listByType(String str, Page page);
}

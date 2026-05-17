package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectThinkingSummary;
import java.util.List;

/* loaded from: PerfectThinkingSummaryService.class */
public interface PerfectThinkingSummaryService extends IService<PerfectThinkingSummary> {
    List<PerfectThinkingSummary> listByKeyWord(String str);
}

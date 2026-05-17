package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectResearchProcess;
import java.util.List;

/* loaded from: PerfectResearchProcessService.class */
public interface PerfectResearchProcessService extends IService<PerfectResearchProcess> {
    List<PerfectResearchProcess> listByKeyWord(String str);
}

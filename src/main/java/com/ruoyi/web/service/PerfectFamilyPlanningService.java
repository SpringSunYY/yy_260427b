package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectFamilyPlanning;
import java.util.List;

/* loaded from: PerfectFamilyPlanningService.class */
public interface PerfectFamilyPlanningService extends IService<PerfectFamilyPlanning> {
    List<PerfectFamilyPlanning> listByKeyWord(String str);
}

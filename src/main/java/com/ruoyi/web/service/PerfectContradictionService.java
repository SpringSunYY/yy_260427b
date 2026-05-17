package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectContradiction;
import java.util.List;

/* loaded from: PerfectContradictionService.class */
public interface PerfectContradictionService extends IService<PerfectContradiction> {
    List<PerfectContradiction> listByKeyWord(String str);
}

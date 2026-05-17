package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectWork;
import java.util.List;

/* loaded from: PerfectWorkService.class */
public interface PerfectWorkService extends IService<PerfectWork> {
    List<PerfectWork> listByKeyWord(String str);
}

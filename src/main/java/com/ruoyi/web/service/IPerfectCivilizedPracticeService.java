package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectCivilizedPractice;
import java.util.List;

/* loaded from: IPerfectCivilizedPracticeService.class */
public interface IPerfectCivilizedPracticeService extends IService<PerfectCivilizedPractice> {
    List<PerfectCivilizedPractice> listByKeyWord(String str);
}

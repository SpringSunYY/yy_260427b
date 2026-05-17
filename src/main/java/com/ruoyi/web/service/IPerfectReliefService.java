package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectRelief;
import java.util.List;

/* loaded from: IPerfectReliefService.class */
public interface IPerfectReliefService extends IService<PerfectRelief> {
    List<PerfectRelief> listByKeyWord(String str);
}

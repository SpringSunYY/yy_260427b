package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectConvenience;
import java.util.List;

/* loaded from: IPerfectConvenienceService.class */
public interface IPerfectConvenienceService extends IService<PerfectConvenience> {
    List<PerfectConvenience> listByKeyWord(String str);
}

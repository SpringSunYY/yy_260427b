package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectTransformSocialTraditions;
import java.util.List;

/* loaded from: PerfectTransformSocialTraditionsService.class */
public interface PerfectTransformSocialTraditionsService extends IService<PerfectTransformSocialTraditions> {
    List<PerfectTransformSocialTraditions> listByKeyWord(String str);
}

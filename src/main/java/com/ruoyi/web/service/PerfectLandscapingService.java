package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectLandscaping;
import java.util.List;

/* loaded from: PerfectLandscapingService.class */
public interface PerfectLandscapingService extends IService<PerfectLandscaping> {
    List<PerfectLandscaping> listByKeyWord(String str);
}

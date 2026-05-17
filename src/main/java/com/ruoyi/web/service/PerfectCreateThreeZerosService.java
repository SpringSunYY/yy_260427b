package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectCreateThreeZeros;
import java.util.List;

/* loaded from: PerfectCreateThreeZerosService.class */
public interface PerfectCreateThreeZerosService extends IService<PerfectCreateThreeZeros> {
    List<PerfectCreateThreeZeros> listByKeyWord(String str);
}

package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectBusinessManagement;
import java.util.List;

/* loaded from: PerfectBusinessManagementService.class */
public interface PerfectBusinessManagementService extends IService<PerfectBusinessManagement> {
    List<PerfectBusinessManagement> listByKeyWord(String str);
}

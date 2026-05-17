package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectPeopleManagement;
import java.util.List;

/* loaded from: PerfectPeopleManagementService.class */
public interface PerfectPeopleManagementService extends IService<PerfectPeopleManagement> {
    List<PerfectPeopleManagement> listByKeyWord(String str);
}

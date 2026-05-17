package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectBuildingManagement;
import java.util.List;

/* loaded from: IPerfectBuildingManagementService.class */
public interface IPerfectBuildingManagementService extends IService<PerfectBuildingManagement> {
    List<PerfectBuildingManagement> listByKeyWord(String str);
}

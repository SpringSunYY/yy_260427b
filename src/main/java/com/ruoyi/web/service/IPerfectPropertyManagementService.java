package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectPropertyManagement;
import com.ruoyi.web.pojo.PropertyManagementDto;
import java.util.List;

/* loaded from: IPerfectPropertyManagementService.class */
public interface IPerfectPropertyManagementService extends IService<PerfectPropertyManagement> {
    List<PerfectPropertyManagement> listByKeyWord(String str);

    String saveDto(PropertyManagementDto propertyManagementDto);

    PropertyManagementDto getByID(String str);

    String updateDto(PropertyManagementDto propertyManagementDto);

    String removeDto(List<String> list);
}

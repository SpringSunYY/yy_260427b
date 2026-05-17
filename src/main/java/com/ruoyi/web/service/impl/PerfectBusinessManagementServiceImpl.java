//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectBusinessManagementMapper;
import com.ruoyi.web.pojo.PerfectBusinessManagement;
import com.ruoyi.web.service.PerfectBusinessManagementService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PerfectBusinessManagementServiceImpl extends ServiceImpl<PerfectBusinessManagementMapper, PerfectBusinessManagement> implements PerfectBusinessManagementService {

    public List<PerfectBusinessManagement> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectBusinessManagement> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectBusinessManagement::getAdministrativeDivision, keyWord).or()
                .like(PerfectBusinessManagement::getBusinessIntroduce, keyWord).or()
                .like(PerfectBusinessManagement::getBusinessRegistrationNumber, keyWord).or()
                .like(PerfectBusinessManagement::getBusinessScope, keyWord).or()
                .like(PerfectBusinessManagement::getBusinessTerm, keyWord).or()
                .like(PerfectBusinessManagement::getContributedCapital, keyWord).or()
                .like(PerfectBusinessManagement::getEmployeesNumber, keyWord).or()
                .like(PerfectBusinessManagement::getIndustryInvolved, keyWord).or()
                .like(PerfectBusinessManagement::getLastName, keyWord).or()
                .like(PerfectBusinessManagement::getLegalRepresentative, keyWord).or()
                .like(PerfectBusinessManagement::getManageType, keyWord).or()
                .like(PerfectBusinessManagement::getName, keyWord).or()
                .like(PerfectBusinessManagement::getOrganizingInstitutionBarCode, keyWord);
        return this.list(wrapper);
    }
}

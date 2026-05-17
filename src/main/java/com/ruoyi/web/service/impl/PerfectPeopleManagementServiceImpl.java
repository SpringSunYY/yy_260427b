//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectPeopleManagementMapper;
import com.ruoyi.web.pojo.PerfectPeopleManagement;
import com.ruoyi.web.service.PerfectPeopleManagementService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectPeopleManagementServiceImpl extends ServiceImpl<PerfectPeopleManagementMapper, PerfectPeopleManagement> implements PerfectPeopleManagementService {

    public List<PerfectPeopleManagement> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectPeopleManagement> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectPeopleManagement::getEmigration, keyWord).or().like(PerfectPeopleManagement::getEmigrationCause, keyWord).or().like(PerfectPeopleManagement::getFather, keyWord).or().like(PerfectPeopleManagement::getFatherIdCard, keyWord).or().like(PerfectPeopleManagement::getHouseholdRelationship, keyWord).or().like(PerfectPeopleManagement::getIdCard, keyWord).or().like(PerfectPeopleManagement::getMaritalStatus, keyWord).or().like(PerfectPeopleManagement::getMate, keyWord).or().like(PerfectPeopleManagement::getMateIdCard, keyWord).or().like(PerfectPeopleManagement::getMather, keyWord).or().like(PerfectPeopleManagement::getMatherIdCard, keyWord).or().like(PerfectPeopleManagement::getName, keyWord).or().like(PerfectPeopleManagement::getNation, keyWord).or().like(PerfectPeopleManagement::getNationality, keyWord).or().like(PerfectPeopleManagement::getOccupation, keyWord).or().like(PerfectPeopleManagement::getPlaceOfDomicile, keyWord).or().like(PerfectPeopleManagement::getTel, keyWord).or().like(PerfectPeopleManagement::getPresentAddress, keyWord);
        return this.list(wrapper);
    }
}

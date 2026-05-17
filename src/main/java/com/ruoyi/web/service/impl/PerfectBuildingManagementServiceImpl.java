//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectBuildingManagementMapper;
import com.ruoyi.web.pojo.PerfectBuildingManagement;
import com.ruoyi.web.service.IPerfectBuildingManagementService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectBuildingManagementServiceImpl extends ServiceImpl<PerfectBuildingManagementMapper, PerfectBuildingManagement> implements IPerfectBuildingManagementService {

    public List<PerfectBuildingManagement> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectBuildingManagement> wapper = new LambdaQueryWrapper<>();
        wapper.like(PerfectBuildingManagement::getAddress, keyWord).or()
                .like(PerfectBuildingManagement::getConstruction, keyWord).or()
                .like(PerfectBuildingManagement::getExclusiveUseOfArea, keyWord).or()
                .like(PerfectBuildingManagement::getFamilyPopulation, keyWord).or()
                .like(PerfectBuildingManagement::getFormerlyLandDeedId, keyWord).or()
                .like(PerfectBuildingManagement::getFormerlyUserMan, keyWord).or()
                .like(PerfectBuildingManagement::getNoRegisteredArea, keyWord).or()
                .like(PerfectBuildingManagement::getHouseOwner, keyWord).or()
                .like(PerfectBuildingManagement::getUseType, keyWord);
        return this.list(wapper);
    }
}

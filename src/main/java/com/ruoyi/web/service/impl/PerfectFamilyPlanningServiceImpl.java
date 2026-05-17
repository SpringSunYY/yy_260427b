//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectFamilyPlanningMapper;
import com.ruoyi.web.pojo.PerfectFamilyPlanning;
import com.ruoyi.web.service.PerfectFamilyPlanningService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectFamilyPlanningServiceImpl extends ServiceImpl<PerfectFamilyPlanningMapper, PerfectFamilyPlanning> implements PerfectFamilyPlanningService {

    public List<PerfectFamilyPlanning> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectFamilyPlanning> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectFamilyPlanning::getText, keyWord).or().like(PerfectFamilyPlanning::getRemark, keyWord).or().like(PerfectFamilyPlanning::getTitle, keyWord).or().like(PerfectFamilyPlanning::getType, keyWord);
        return this.list(wrapper);
    }
}

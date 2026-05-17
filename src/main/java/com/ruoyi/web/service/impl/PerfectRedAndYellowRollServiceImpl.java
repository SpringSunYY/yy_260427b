//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectRedAndYellowRollMapper;
import com.ruoyi.web.pojo.PerfectRedAndYellowRoll;
import com.ruoyi.web.service.PerfectRedAndYellowRollService;
import org.springframework.stereotype.Service;

@Service
public class PerfectRedAndYellowRollServiceImpl extends ServiceImpl<PerfectRedAndYellowRollMapper, PerfectRedAndYellowRoll> implements PerfectRedAndYellowRollService {

    public Page<PerfectRedAndYellowRoll> listByKeyWord(String keyWord, Page page) {
        LambdaQueryWrapper<PerfectRedAndYellowRoll> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectRedAndYellowRoll::getCause, keyWord).or().like(PerfectRedAndYellowRoll::getName, keyWord).or().like(PerfectRedAndYellowRoll::getType, keyWord);
        return page(page, wrapper);
    }

    public Page<PerfectRedAndYellowRoll> listByType(String type, Page page) {
        LambdaQueryWrapper<PerfectRedAndYellowRoll> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectRedAndYellowRoll::getType, type);
        return page(page, wrapper);
    }
}

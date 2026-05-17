//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectContradictionMapper;
import com.ruoyi.web.pojo.PerfectContradiction;
import com.ruoyi.web.service.PerfectContradictionService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectContradictionServiceImpl extends ServiceImpl<PerfectContradictionMapper, PerfectContradiction> implements PerfectContradictionService {

    public List<PerfectContradiction> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectContradiction> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectContradiction::getBasic, keyWord).or().like(PerfectContradiction::getBody, keyWord).or().like(PerfectContradiction::getTitle, keyWord).or().like(PerfectContradiction::getEvolve, keyWord).or().like(PerfectContradiction::getMeasure, keyWord).or().like(PerfectContradiction::getReason, keyWord).or().like(PerfectContradiction::getStatus, keyWord);
        return this.list(wrapper);
    }
}

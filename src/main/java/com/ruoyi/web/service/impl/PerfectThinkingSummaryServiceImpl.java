//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectThinkingSummaryMapper;
import com.ruoyi.web.pojo.PerfectThinkingSummary;
import com.ruoyi.web.service.PerfectThinkingSummaryService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectThinkingSummaryServiceImpl extends ServiceImpl<PerfectThinkingSummaryMapper, PerfectThinkingSummary> implements PerfectThinkingSummaryService {

    public List<PerfectThinkingSummary> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectThinkingSummary> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectThinkingSummary::getPeople, keyWord).or().like(PerfectThinkingSummary::getText, keyWord).or().like(PerfectThinkingSummary::getTime, keyWord).or().like(PerfectThinkingSummary::getTitle, keyWord).or().like(PerfectThinkingSummary::getType, keyWord);
        return list(wrapper);
    }
}

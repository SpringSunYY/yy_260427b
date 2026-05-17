//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectResearchProcessMapper;
import com.ruoyi.web.pojo.PerfectResearchProcess;
import com.ruoyi.web.service.PerfectResearchProcessService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectResearchProcessServiceImpl extends ServiceImpl<PerfectResearchProcessMapper, PerfectResearchProcess> implements PerfectResearchProcessService {

    public List<PerfectResearchProcess> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectResearchProcess> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectResearchProcess::getPeople, keyWord).or().like(PerfectResearchProcess::getText, keyWord).or().like(PerfectResearchProcess::getTime, keyWord).or().like(PerfectResearchProcess::getTitle, keyWord).or().like(PerfectResearchProcess::getType, keyWord);
        return this.list(wrapper);
    }
}

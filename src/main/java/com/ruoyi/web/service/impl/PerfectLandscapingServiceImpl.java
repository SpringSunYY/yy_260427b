//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectLandscapingMapper;
import com.ruoyi.web.pojo.PerfectLandscaping;
import com.ruoyi.web.service.PerfectLandscapingService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectLandscapingServiceImpl extends ServiceImpl<PerfectLandscapingMapper, PerfectLandscaping> implements PerfectLandscapingService {

    public List<PerfectLandscaping> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectLandscaping> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectLandscaping::getArea, keyWord).or().like(PerfectLandscaping::getCoverArea, keyWord).or().like(PerfectLandscaping::getFractionOfCoverage, keyWord).or().like(PerfectLandscaping::getFreePark, keyWord).or().like(PerfectLandscaping::getGreeningRate, keyWord).or().like(PerfectLandscaping::getPark, keyWord).or().like(PerfectLandscaping::getPerCapita, keyWord);
        return this.list(wrapper);
    }
}

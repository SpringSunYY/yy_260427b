//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectTransformSocialTraditionsMapper;
import com.ruoyi.web.pojo.PerfectTransformSocialTraditions;
import com.ruoyi.web.service.PerfectTransformSocialTraditionsService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectTransformSocialTraditionsServiceImpl extends ServiceImpl<PerfectTransformSocialTraditionsMapper, PerfectTransformSocialTraditions> implements PerfectTransformSocialTraditionsService {

    public List<PerfectTransformSocialTraditions> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectTransformSocialTraditions> wrapper = new LambdaQueryWrapper<>();
       wrapper.like(PerfectTransformSocialTraditions::getText, keyWord).or().like(PerfectTransformSocialTraditions::getTitle, keyWord);
        return this.list(wrapper);
    }
}

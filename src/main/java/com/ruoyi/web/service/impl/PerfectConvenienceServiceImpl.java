//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectConvenienceMapper;
import com.ruoyi.web.pojo.PerfectConvenience;
import com.ruoyi.web.service.IPerfectConvenienceService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectConvenienceServiceImpl extends ServiceImpl<PerfectConvenienceMapper, PerfectConvenience> implements IPerfectConvenienceService {

    public List<PerfectConvenience> listByKeyWord(String word) {
        LambdaQueryWrapper<PerfectConvenience> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectConvenience::getOfficeName, word).or().like(PerfectConvenience::getId, word).or().like(PerfectConvenience::getText, word).or().like(PerfectConvenience::getMaterialTemplate, word).or().like(PerfectConvenience::getMaterialTemplateurl, word).or().like(PerfectConvenience::getUploaderId, word);
        return this.list(wrapper);
    }
}

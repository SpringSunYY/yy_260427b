//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectThreeWorkOpenMapper;
import com.ruoyi.web.pojo.PerfectThreeWorkOpen;
import com.ruoyi.web.service.PerfectThreeWorkOpenService;
import org.springframework.stereotype.Service;

@Service
public class PerfectThreeWorkOpenServiceImpl extends ServiceImpl<PerfectThreeWorkOpenMapper, PerfectThreeWorkOpen> implements PerfectThreeWorkOpenService {

    public Page<PerfectThreeWorkOpen> listByKeyWord(String keyWord, Page page) {
        LambdaQueryWrapper<PerfectThreeWorkOpen> wrapper = new LambdaQueryWrapper<>();
        LambdaQueryWrapper<PerfectThreeWorkOpen> like = wrapper.like(PerfectThreeWorkOpen::getPlan, keyWord).or().like(PerfectThreeWorkOpen::getScope, keyWord).or().like(PerfectThreeWorkOpen::getSummarize, keyWord).or().like(PerfectThreeWorkOpen::getTitle, keyWord).or().like(PerfectThreeWorkOpen::getType, keyWord);
        return page(page, wrapper);
    }

    public Page<PerfectThreeWorkOpen> listByType(String type, Page page) {
        LambdaQueryWrapper<PerfectThreeWorkOpen> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectThreeWorkOpen::getType, type);
        return page(page, wrapper);
    }
}

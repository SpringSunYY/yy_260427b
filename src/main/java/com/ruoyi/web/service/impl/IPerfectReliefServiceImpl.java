//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectReliefMapper;
import com.ruoyi.web.pojo.PerfectRelief;
import com.ruoyi.web.service.IPerfectReliefService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IPerfectReliefServiceImpl extends ServiceImpl<PerfectReliefMapper, PerfectRelief> implements IPerfectReliefService {

    public List<PerfectRelief> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectRelief> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectRelief::getMoney, keyWord).or()
                .like(PerfectRelief::getObject, keyWord).or()
                .like(PerfectRelief::getPeopleNumber, keyWord).or()
                .like(PerfectRelief::getPrincipal, keyWord).or()
                .like(PerfectRelief::getProject, keyWord).or()
                .like(PerfectRelief::getRemark, keyWord).or()
                .like(PerfectRelief::getText, keyWord);
        return this.list(wrapper);
    }
}

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectWorkMapper;
import com.ruoyi.web.pojo.PerfectWork;
import com.ruoyi.web.service.PerfectWorkService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectWorkServiceImpl extends ServiceImpl<PerfectWorkMapper, PerfectWork> implements PerfectWorkService {

    public List<PerfectWork> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectWork> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectWork::getPeople, keyWord).or().like(PerfectWork::getText, keyWord).or().like(PerfectWork::getTime, keyWord).or().like(PerfectWork::getTitle, keyWord).or().like(PerfectWork::getType, keyWord);
        return this.list(wrapper);
    }
}

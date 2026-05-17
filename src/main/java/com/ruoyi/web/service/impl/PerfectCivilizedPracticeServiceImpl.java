//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectCivilizedPracticeMapper;
import com.ruoyi.web.pojo.PerfectCivilizedPractice;
import com.ruoyi.web.service.IPerfectCivilizedPracticeService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectCivilizedPracticeServiceImpl extends ServiceImpl<PerfectCivilizedPracticeMapper, PerfectCivilizedPractice> implements IPerfectCivilizedPracticeService {

    public List<PerfectCivilizedPractice> listByKeyWord(String word) {
        LambdaQueryWrapper<PerfectCivilizedPractice> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectCivilizedPractice::getPracticalContent, word).or().like(PerfectCivilizedPractice::getPracticalFileurl, word).or().like(PerfectCivilizedPractice::getPracticalContent, word);
        return this.list(wrapper);
    }
}

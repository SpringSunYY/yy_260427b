//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectBacklogMapper;
import com.ruoyi.web.pojo.PerfectBacklog;
import com.ruoyi.web.service.PerfectBacklogService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PerfectBacklogServiceImpl extends ServiceImpl<PerfectBacklogMapper, PerfectBacklog> implements PerfectBacklogService {

    public List<PerfectBacklog> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectBacklog> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectBacklog::getTitle, keyWord);
        return this.list(wrapper);
    }
}

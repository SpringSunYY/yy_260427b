//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.mapper.PerfectCreateThreeZerosMapper;
import com.ruoyi.web.pojo.PerfectCreateThreeZeros;
import com.ruoyi.web.service.PerfectCreateThreeZerosService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PerfectCreateThreeZerosServiceImpl extends ServiceImpl<PerfectCreateThreeZerosMapper, PerfectCreateThreeZeros> implements PerfectCreateThreeZerosService {
    @Autowired
    private ISysUserService userService;

    public List<PerfectCreateThreeZeros> listByKeyWord(String keyWord) {
        LambdaQueryWrapper<PerfectCreateThreeZeros> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectCreateThreeZeros::getText, keyWord).or().like(PerfectCreateThreeZeros::getStatus, keyWord).or().like(PerfectCreateThreeZeros::getTitle, keyWord);
        List<PerfectCreateThreeZeros> list = this.list(wrapper);

        for(PerfectCreateThreeZeros perfectCreateThreeZeros : list) {
            SysUser createMan = this.userService.selectUserById(perfectCreateThreeZeros.getCreateMan());
            SysUser updateMan = this.userService.selectUserById(perfectCreateThreeZeros.getFinallyUpdateMan());
            perfectCreateThreeZeros.setCreateName(createMan.getUserName());
            perfectCreateThreeZeros.setUpdateName(updateMan.getUserName());
        }

        return list;
    }
}

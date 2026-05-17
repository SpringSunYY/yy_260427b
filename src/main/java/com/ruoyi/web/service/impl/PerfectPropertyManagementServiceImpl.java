//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectPropertyManagementMapper;
import com.ruoyi.web.pojo.PerfectPropertyManagement;
import com.ruoyi.web.pojo.PerfectShareholderRatio;
import com.ruoyi.web.pojo.PropertyManagementDto;
import com.ruoyi.web.service.IPerfectPropertyManagementService;
import com.ruoyi.web.service.IPerfectShareholderRatioService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PerfectPropertyManagementServiceImpl extends ServiceImpl<PerfectPropertyManagementMapper, PerfectPropertyManagement> implements IPerfectPropertyManagementService {
    @Autowired
    private IPerfectShareholderRatioService perfectShareholderRatioService;

    public List<PerfectPropertyManagement> listByKeyWord(String word) {
        LambdaQueryWrapper<PerfectPropertyManagement> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PerfectPropertyManagement::getPropertyName, word).or().like(PerfectPropertyManagement::getPropertyRights, word).or().like(PerfectPropertyManagement::getPropertyType, word).or().like(PerfectPropertyManagement::getFundingAmount, word).or().like(PerfectPropertyManagement::getCharter, word).or().like(PerfectPropertyManagement::getIntroduce, word);
        return this.list(wrapper);
    }

    @Transactional
    public String saveDto(PropertyManagementDto propertyManagementDto) {
        this.save(propertyManagementDto);
        List<PerfectShareholderRatio> perfectShareholderRatio = propertyManagementDto.getShareholderRatio();
        perfectShareholderRatio = perfectShareholderRatio.stream().peek(item -> item.setCqid(propertyManagementDto.getId())).collect(Collectors.toList());
        this.perfectShareholderRatioService.saveBatch(perfectShareholderRatio);
        return "添加成功";
    }

    @Transactional
    public PropertyManagementDto getByID(String id) {
        PerfectPropertyManagement perfectPropertyManagement = this.getById(id);
        PropertyManagementDto propertyManagementDto = new PropertyManagementDto();
        BeanUtils.copyProperties(perfectPropertyManagement, propertyManagementDto);
        LambdaQueryWrapper<PerfectShareholderRatio> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PerfectShareholderRatio::getCqid, perfectPropertyManagement.getId());
        List<PerfectShareholderRatio> perfectShareholderRatios = this.perfectShareholderRatioService.list(queryWrapper);
        propertyManagementDto.setShareholderRatio(perfectShareholderRatios);
        return propertyManagementDto;
    }

    @Transactional
    public String updateDto(PropertyManagementDto propertyManagementDto) {
        this.updateById(propertyManagementDto);
        LambdaQueryWrapper<PerfectShareholderRatio> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PerfectShareholderRatio::getCqid, propertyManagementDto.getId());
        this.perfectShareholderRatioService.remove(queryWrapper);
        List<PerfectShareholderRatio> perfectShareholderRatio = propertyManagementDto.getShareholderRatio();
        perfectShareholderRatio = perfectShareholderRatio.stream().peek((item) -> item.setCqid(propertyManagementDto.getId())).collect(Collectors.toList());
        this.perfectShareholderRatioService.saveBatch(perfectShareholderRatio);
        return "修改成功";
    }

    @Transactional
    public String removeDto(List<String> ids) {
        this.removeByIds(ids);
        LambdaQueryWrapper<PerfectShareholderRatio> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.in(PerfectShareholderRatio::getCqid, ids);
        this.perfectShareholderRatioService.remove(lambdaQueryWrapper);
        return "删除成功";
    }
}

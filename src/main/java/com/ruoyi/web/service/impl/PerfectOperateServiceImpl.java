//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectOperateMapper;
import com.ruoyi.web.pojo.PerfectOperate;
import com.ruoyi.web.service.IPerfectOperateService;
import com.ruoyi.web.util.MinioUtil;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PerfectOperateServiceImpl extends ServiceImpl<PerfectOperateMapper, PerfectOperate> implements IPerfectOperateService {
    private static final Logger log = LoggerFactory.getLogger(PerfectOperateServiceImpl.class);
    @Autowired
    private PerfectOperateMapper perfectOperateMapper;
    @Value("${minio.bucketName}")
    private String bucketName;
    @Autowired
    private MinioUtil minioUtil;

    public List<PerfectOperate> perfectMeetingSelect(String type) {
        LambdaQueryWrapper<PerfectOperate> wrapper = new LambdaQueryWrapper<>();
        List<PerfectOperate> list = this.perfectOperateMapper.selectList(wrapper);

        for(PerfectOperate perfectOperate : list) {
            String file = perfectOperate.getFile();
            if (!"".equals(file) && null != file) {
                String objectUrl;
                try {
                    objectUrl = this.minioUtil.getObjectUrl(this.bucketName, file);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                perfectOperate.setFiles(objectUrl);
            }
        }

        return list;
    }

    @Transactional
    public List<PerfectOperate> perfectMeetingAdd(List<PerfectOperate> perfectOperateList) {
        for(PerfectOperate perfectOperate : perfectOperateList) {
            String file = perfectOperate.getFile();
            String name = perfectOperate.getName();
            String type = perfectOperate.getType();
            Long orderNumber = perfectOperate.getOrderNumber();
            LambdaQueryWrapper<PerfectOperate> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(PerfectOperate::getFile, file).eq(PerfectOperate::getName, name).eq(PerfectOperate::getType, type).eq(PerfectOperate::getOrderNumber, orderNumber);
            List<PerfectOperate> list = this.perfectOperateMapper.selectList(wrapper);
            if (list.isEmpty()) {
                this.perfectOperateMapper.insert(perfectOperate);
            }
        }

        for(PerfectOperate perfectOperate : perfectOperateList) {
            String file = perfectOperate.getFile();
            if (!"".equals(file) && null != file) {
                String objectUrl;
                try {
                    objectUrl = this.minioUtil.getObjectUrl(this.bucketName, file);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                perfectOperate.setFiles(objectUrl);
            }
        }

        return perfectOperateList;
    }

    @Transactional
    public List<PerfectOperate> perfectMeetingUpdate(List<PerfectOperate> perfectOperateList) {
        for(PerfectOperate perfectOperate : perfectOperateList) {
            Long id = perfectOperate.getId();
            String file = perfectOperate.getFile();
            String name = perfectOperate.getName();
            String type = perfectOperate.getType();
            Long orderNumber = perfectOperate.getOrderNumber();
            LambdaQueryWrapper<PerfectOperate> wrapper1 = new LambdaQueryWrapper<>();
            wrapper1.eq(PerfectOperate::getFile, file).eq(PerfectOperate::getName, name).eq(PerfectOperate::getType, type).eq(PerfectOperate::getOrderNumber, orderNumber).ne(PerfectOperate::getId, id);
            List<PerfectOperate> list1 = this.perfectOperateMapper.selectList(wrapper1);
            if (list1.isEmpty()) {
                this.perfectOperateMapper.updateById(perfectOperate);
            }
        }

        for(PerfectOperate perfectOperate : perfectOperateList) {
            String file = perfectOperate.getFile();
            if (!"".equals(file) && null != file) {
                String objectUrl;
                try {
                    objectUrl = this.minioUtil.getObjectUrl(this.bucketName, file);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                perfectOperate.setFiles(objectUrl);
            }
        }

        return perfectOperateList;
    }
}

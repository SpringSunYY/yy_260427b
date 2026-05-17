package com.ruoyi.web.common;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.IServiceCommon;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import com.ruoyi.web.pojo.VO.ListFileVoCommon;
import com.ruoyi.web.util.RedisUtil;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/* loaded from: SetFilePathCommon.class */
public class SetFilePathCommon {
    public static String getPath(List<FileUploadVo> fileUploadVos) {
        List<String> filePathList = new ArrayList<>();
        for (FileUploadVo fileUploadVo : fileUploadVos) {
            filePathList.add(fileUploadVo.getNames());
        }
        return filePathList.toString().substring(1, filePathList.toString().length() - 1);
    }

    public static List<FileUploadVo> setPathVo(String filePath) {
        List<FileUploadVo> vos = new ArrayList<>();
        if (null != filePath && !"".equals(filePath)) {
            for (String s : filePath.split(",")) {
                Object o = RedisUtil.redis.opsForValue().get(s.trim());
                FileUploadVo vo = new FileUploadVo();
                BeanUtil.copyProperties(o, vo, new String[0]);
                vos.add(vo);
            }
        }
        return vos;
    }

    public static void saveToRedis(List<FileUploadVo> filePath) {
        for (FileUploadVo fileUploadVo : filePath) {
            String toJSONString = JSON.toJSONString(fileUploadVo);
            RedisUtil.redis.delete(fileUploadVo.getNames());
            RedisUtil.redis.opsForValue().append(fileUploadVo.getNames(), toJSONString);
        }
    }

    public static void removeRedisKey(IService server, List<String> ids) {
        for (Object t : server.listByIds(ids)) {
            IServiceCommon common = new IServiceCommon();
            BeanUtil.copyProperties(t, common, new String[0]);
            String file = common.getFile();
            if (null != file) {
                for (String s : file.split(",")) {
                    RedisUtil.redis.delete(s);
                }
            }
        }
    }

    public static void removeRedisKey(String fileName) {
        RedisUtil.redis.delete(fileName);
    }

    public static String fileSaveOrUpdate(Object filePath) {
        ListFileVoCommon common = new ListFileVoCommon();
        BeanUtil.copyProperties(filePath, common, new String[0]);
        List<FileUploadVo> listVo = common.getFilePath();
        //数据校验
        if (CollectionUtils.isEmpty(listVo)) {
            return null;
        }
        List<FileUploadVo> validateList = new ArrayList<>();
        for (FileUploadVo fileUploadVo : listVo) {
           if (StringUtils.hasText(fileUploadVo.getNames())) {
               validateList.add(fileUploadVo);
           }
        }
        if (validateList.isEmpty()) {
            return null;
        }
        saveToRedis(validateList);
        return getPath(validateList);
    }
}

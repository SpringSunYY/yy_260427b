//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectDictMapper;
import com.ruoyi.web.pojo.PerfectDict;
import com.ruoyi.web.service.IPerfectDictService;
import com.ruoyi.web.util.Util;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PerfectDictServiceImpl extends ServiceImpl<PerfectDictMapper, PerfectDict> implements IPerfectDictService {
    private static final Logger log = LoggerFactory.getLogger(PerfectDictServiceImpl.class);
    @Autowired
    private PerfectDictMapper perfectDictMapper;

    public List<PerfectDict> perfectDictSelect(String dictState) {
        LambdaQueryWrapper<PerfectDict> wrapper = new LambdaQueryWrapper<>();
        if (!"".equals(dictState) && null != dictState) {
            wrapper.eq(PerfectDict::getDictState, dictState);
        }

        List<PerfectDict> list = this.perfectDictMapper.selectList(wrapper);
        return list.isEmpty() ? list : list.stream().sorted(Comparator.comparing(PerfectDict::getDictValue).reversed()).collect(Collectors.toList());
    }

    @Transactional
    public String perfectDictAdd(PerfectDict perfectDict) {
        String dictState = perfectDict.getDictState();
        String s = Util.stringTest(dictState);
        String dictValue = perfectDict.getDictValue();
        String s1 = Util.stringTest(dictValue);
        String dictContent = perfectDict.getDictContent();
        String s2 = Util.stringTest(dictContent);
        Integer sort = perfectDict.getSort();
        String s3 = Util.stringTest(String.valueOf(sort));
        if (!"长度符合规范".equals(s)) {
            return "所属" + s;
        } else if (!"长度符合规范".equals(s1)) {
            return "字典值" + s1;
        } else if (!"长度符合规范".equals(s2)) {
            return "字典内容" + s2;
        } else if (!"长度符合规范".equals(s3)) {
            return "排序" + s3;
        } else {
            LambdaQueryWrapper<PerfectDict> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(PerfectDict::getDictState, dictState);
            List<PerfectDict> perfectDict1 = this.perfectDictMapper.selectList(wrapper);
            if (!perfectDict1.isEmpty()) {
                for(PerfectDict perfectDict2 : perfectDict1) {
                    String dictValue1 = perfectDict2.getDictValue();
                    String dictContent1 = perfectDict2.getDictContent();
                    Integer sort1 = perfectDict2.getSort();
                    if (dictValue1.equals(dictValue)) {
                        return "字典值已存在";
                    }

                    if (dictContent1.equals(dictContent)) {
                        return "字典内容已存在";
                    }

                    if (sort1.equals(sort)) {
                        return "排序号已存在";
                    }
                }
            }

            this.perfectDictMapper.insert(perfectDict);
            log.info("字典项添加成功！ {}", perfectDict);
            return "添加成功";
        }
    }

    public List<PerfectDict> perfectDictGetInfo(List<String> idList) {
        List<PerfectDict> list = new ArrayList<>();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectDict perfectDict = this.perfectDictMapper.selectById(id);
                list.add(perfectDict);
            }
        }

        return list;
    }

    @Transactional
    public String perfectDictUpdate(PerfectDict perfectDict) {
        Long id = perfectDict.getId();
        String dictState = perfectDict.getDictState();
        String s = Util.stringTest(dictState);
        String dictValue = perfectDict.getDictValue();
        String s1 = Util.stringTest(dictValue);
        String dictContent = perfectDict.getDictContent();
        String s2 = Util.stringTest(dictContent);
        Integer sort = perfectDict.getSort();
        String s3 = Util.stringTest(String.valueOf(sort));
        if (!"长度符合规范".equals(s)) {
            return "所属" + s;
        } else if (!"长度符合规范".equals(s1)) {
            return "字典值" + s1;
        } else if (!"长度符合规范".equals(s2)) {
            return "字典内容" + s2;
        } else if (!"长度符合规范".equals(s3)) {
            return "排序" + s3;
        } else {
            LambdaQueryWrapper<PerfectDict> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(PerfectDict::getDictState, dictState).ne(PerfectDict::getId, id);
            List<PerfectDict> perfectDict1 = this.perfectDictMapper.selectList(wrapper);
            if (!perfectDict1.isEmpty()) {
                for(PerfectDict perfectDict2 : perfectDict1) {
                    String dictValue1 = perfectDict2.getDictValue();
                    String dictContent1 = perfectDict2.getDictContent();
                    Integer sort1 = perfectDict2.getSort();
                    if (dictValue1.equals(dictValue)) {
                        return "字典值已存在";
                    }

                    if (dictContent1.equals(dictContent)) {
                        return "字典内容已存在";
                    }

                    if (sort1.equals(sort)) {
                        return "排序号已存在";
                    }
                }
            }

            this.perfectDictMapper.updateById(perfectDict);
            log.info("字典项更新成功！ {}", perfectDict);
            return "更新成功";
        }
    }

    @Transactional
    public String perfectDictRemove(List<String> idList) {
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectDict perfectDict = this.perfectDictMapper.selectById(id);
                if (null == perfectDict) {
                    return "未发现该字典项信息";
                }

                this.perfectDictMapper.deleteById(id);
                log.info("字典项删除成功！ {}", id);
            }

            return "删除成功";
        } else {
            return "提交参数异常！";
        }
    }
}

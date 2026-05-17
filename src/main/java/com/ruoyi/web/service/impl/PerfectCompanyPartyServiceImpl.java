//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectCompanyPartyMapper;
import com.ruoyi.web.mapper.PerfectPartyMapper;
import com.ruoyi.web.pojo.PerfectCompanyParty;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.service.IPerfectCompanyPartyService;
import com.ruoyi.web.util.Util;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PerfectCompanyPartyServiceImpl extends ServiceImpl<PerfectCompanyPartyMapper, PerfectCompanyParty> implements IPerfectCompanyPartyService {

    private static final Logger log = LoggerFactory.getLogger(PerfectCompanyPartyServiceImpl.class);

    @Autowired
    private PerfectCompanyPartyMapper perfectCompanyPartyMapper;

    @Autowired
    private PerfectPartyMapper perfectPartyMapper;

    public List<PerfectCompanyParty> perfectDictSelect() {
        LambdaQueryWrapper<PerfectCompanyParty> wrapper = new LambdaQueryWrapper<>();
        List<PerfectCompanyParty> list = this.perfectCompanyPartyMapper.selectList(wrapper);
        if (list.isEmpty()) {
            return list;
        } else {
            for(PerfectCompanyParty perfectCompanyParty : list) {
                Long id = perfectCompanyParty.getId();
                LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                wrapper1.eq(PerfectParty::getOrganization, id);
                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                Integer count = perfectParties.size();
                perfectCompanyParty.setCount(count);
            }

            return list.stream().sorted(Comparator.comparing(PerfectCompanyParty::getCreateTime).reversed()).collect(Collectors.toList());
        }
    }

    public String perfectDictAdd(PerfectCompanyParty perfectCompanyParty) {
        String organizationName = perfectCompanyParty.getOrganizationName();
        String s = Util.stringTest(organizationName);
        if (!"长度符合规范".equals(s)) {
            return "组织全称" + s;
        } else {
            String organizationNames = perfectCompanyParty.getOrganizationNames();
            String s1 = Util.stringTest(organizationNames);
            if (!"长度符合规范".equals(s1)) {
                return "组织简称" + s1;
            } else {
                String establishDate = perfectCompanyParty.getEstablishDate();
                String s2 = Util.dateTest(establishDate);
                if (!"时间符合规范".equals(s2)) {
                    return "成立时间" + s2;
                } else {
                    String organizationIntroduce = perfectCompanyParty.getOrganizationIntroduce();
                    String s3 = Util.stringTest(organizationIntroduce);
                    if (!"长度符合规范".equals(s3)) {
                        return "组织简介" + s3;
                    } else {
                        String organizationAddress = perfectCompanyParty.getOrganizationAddress();
                        String s4 = Util.stringTest(organizationAddress);
                        if (!"长度符合规范".equals(s4)) {
                            return "联系地址" + s4;
                        } else {
                            String companyName = perfectCompanyParty.getCompanyName();
                            String s5 = Util.stringTest(companyName);
                            if (!"长度符合规范".equals(s5)) {
                                return "单位名称" + s5;
                            } else {
                                LambdaQueryWrapper<PerfectCompanyParty> wrapper = new LambdaQueryWrapper<>();
                                wrapper.eq(PerfectCompanyParty::getOrganizationName, organizationName)
                                        .eq(PerfectCompanyParty::getCompanyName, companyName);
                                List<PerfectCompanyParty> perfectCompanyParties = this.perfectCompanyPartyMapper.selectList(wrapper);
                                if (!perfectCompanyParties.isEmpty()) {
                                    return "该组织全称和单位名称的信息已存在，请重新操作！";
                                } else {
                                    this.perfectCompanyPartyMapper.insert(perfectCompanyParty);
                                    log.info("党组织单位信息添加成功 {}", perfectCompanyParty);
                                    return "新增成功";
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public List<PerfectCompanyParty> perfectDictGetInfo(List<String> idList) {
        List<PerfectCompanyParty> list = new ArrayList<>();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectCompanyParty perfectCompanyParty = this.perfectCompanyPartyMapper.selectById(id);
                list.add(perfectCompanyParty);
            }
        }

        return list;
    }

    public String perfectDictUpdate(PerfectCompanyParty perfectCompanyParty) {
        Long id = perfectCompanyParty.getId();
        String organizationName = perfectCompanyParty.getOrganizationName();
        String s = Util.stringTest(organizationName);
        if (!"长度符合规范".equals(s)) {
            return "组织全称" + s;
        } else {
            String organizationNames = perfectCompanyParty.getOrganizationNames();
            String s1 = Util.stringTest(organizationNames);
            if (!"长度符合规范".equals(s1)) {
                return "组织简称" + s1;
            } else {
                String establishDate = perfectCompanyParty.getEstablishDate();
                String s2 = Util.dateTest(establishDate);
                if (!"时间符合规范".equals(s2)) {
                    return "成立时间" + s2;
                } else {
                    String organizationIntroduce = perfectCompanyParty.getOrganizationIntroduce();
                    String s3 = Util.stringTest(organizationIntroduce);
                    if (!"长度符合规范".equals(s3)) {
                        return "组织简介" + s3;
                    } else {
                        String organizationAddress = perfectCompanyParty.getOrganizationAddress();
                        String s4 = Util.stringTest(organizationAddress);
                        if (!"长度符合规范".equals(s4)) {
                            return "联系地址" + s4;
                        } else {
                            String companyName = perfectCompanyParty.getCompanyName();
                            String s5 = Util.stringTest(companyName);
                            if (!"长度符合规范".equals(s5)) {
                                return "单位名称" + s5;
                            } else {
                                LambdaQueryWrapper<PerfectCompanyParty> wrapper = new LambdaQueryWrapper<>();
                                wrapper.eq(PerfectCompanyParty::getOrganizationName, organizationName).eq(PerfectCompanyParty::getCompanyName, companyName).ne(PerfectCompanyParty::getId, id);
                                List<PerfectCompanyParty> perfectCompanyParties = this.perfectCompanyPartyMapper.selectList(wrapper);
                                if (!perfectCompanyParties.isEmpty()) {
                                    return "该组织全称和单位名称的信息已存在，请重新操作！";
                                } else {
                                    this.perfectCompanyPartyMapper.updateById(perfectCompanyParty);
                                    log.info("党组织单位信息更新成功 {}", perfectCompanyParty);
                                    return "更新成功";
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public String perfectDictRemove(List<String> idList) {
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectCompanyParty perfectCompanyParty = this.perfectCompanyPartyMapper.selectById(id);
                if (null == perfectCompanyParty) {
                    return "未发现该单位组织信息";
                }

                this.perfectCompanyPartyMapper.deleteById(id);
                log.info("该单位组织信息删除成功！ {}", id);
            }

            return "删除成功";
        } else {
            return "提交参数异常";
        }
    }
}

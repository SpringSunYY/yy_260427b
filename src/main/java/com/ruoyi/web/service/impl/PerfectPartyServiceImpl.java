//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.mapper.PerfectPartyMapper;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.service.IPerfectPartyService;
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
public class PerfectPartyServiceImpl extends ServiceImpl<PerfectPartyMapper, PerfectParty> implements IPerfectPartyService {
    private static final Logger log = LoggerFactory.getLogger(PerfectPartyServiceImpl.class);
    @Autowired
    private PerfectPartyMapper perfectPartyMapper;

    public List<PerfectParty> perfectPartySelect(String name, String startTime, String endTime, String userType) {
        LambdaQueryWrapper<PerfectParty> wrapper = new LambdaQueryWrapper<>();
        if (null != name && !name.isEmpty()) {
            wrapper.like(PerfectParty::getName, name);
        }

        if (null != startTime && !startTime.isEmpty() && null != endTime && !endTime.isEmpty()) {
            wrapper.ge(PerfectParty::getJoinDate, startTime).le(PerfectParty::getJoinDate, endTime);
        }

        if (null != userType && !userType.isEmpty()) {
            wrapper.eq(PerfectParty::getCategory, userType);
        }

        List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper);
        return perfectParties.isEmpty() ? perfectParties : perfectParties.stream().sorted(Comparator.comparing(PerfectParty::getCreateTime).reversed()).collect(Collectors.toList());
    }

    @Transactional
    public String perfectPartyAdd(PerfectParty perfectParty) {
        String phone = perfectParty.getPhone();
        LambdaQueryWrapper<PerfectParty> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectParty::getPhone, phone);
        PerfectParty perfectParty1 = this.perfectPartyMapper.selectOne(wrapper);
        if (null != perfectParty1) {
            return "该手机号码以绑定用户信息，请重新操作！";
        } else {
            String name = perfectParty.getName();
            String race = perfectParty.getRace();
            String birthTime = perfectParty.getBirthTime();
            String userState = perfectParty.getUserState();
            String gender = perfectParty.getGender();
            String category = perfectParty.getCategory();
            if (null != category && !category.isEmpty()) {
                String applyJoinDate = perfectParty.getApplyJoinDate();
                String s3 = Util.dateTest(applyJoinDate);
                String joinDate = perfectParty.getJoinDate();
                String s4 = Util.dateTest(joinDate);
                String formalDate = perfectParty.getFormalDate();
                String s5 = Util.dateTest(formalDate);
                if ("时间符合规范".equals(s3) && "时间符合规范".equals(s4) && "时间符合规范".equals(s5)) {
                    if (null != gender && !gender.isEmpty()) {
                        if (null != race && !race.isEmpty()) {
                            if (null != userState && !userState.isEmpty()) {
                                String s6 = Util.dateTest(birthTime);
                                if (!"时间符合规范".equals(s6)) {
                                    return "时间不能为空或格式不符合规范";
                                } else {
                                    String s = Util.nameTest(name);
                                    if (!"姓名检验合格".equals(s)) {
                                        return s;
                                    } else {
                                        String s1 = Util.phoneTest(phone);
                                        if (!"手机号码检验合格".equals(s1)) {
                                            return s1;
                                        } else {
                                            String cardId = perfectParty.getCardId();
                                            if (null != cardId && !cardId.isEmpty()) {
                                                String s2 = Util.identityTest(cardId);
                                                if ("身份证号码不符合规范".equals(s2)) {
                                                    return s2;
                                                }
                                            }

                                            String address = perfectParty.getAddress();
                                            if (null != address && address.length() > 85) {
                                                return "地址长度超出界限";
                                            } else {
                                                String nationality = perfectParty.getNationality();
                                                if (null != nationality && nationality.length() > 85) {
                                                    return "籍贯长度超出界限";
                                                } else {
                                                    this.perfectPartyMapper.insert(perfectParty);
                                                    log.info("添加党员基本信息成功！ {}", perfectParty);
                                                    return "新增成功";
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                return "党员状态不能为空";
                            }
                        } else {
                            return "民族不能为空";
                        }
                    } else {
                        return "性别不能为空";
                    }
                } else {
                    return "时间不能为空或格式不符合规范";
                }
            } else {
                return "人员类别不能为空";
            }
        }
    }

    public List<PerfectParty> perfectPartyGetInfo(List<String> idList) {
        List<PerfectParty> list = new ArrayList<>();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectParty perfectParty = this.perfectPartyMapper.selectById(id);
                list.add(perfectParty);
            }
        }

        return list;
    }

    @Transactional
    public String perfectPartyUpdate(PerfectParty perfectParty) {
        Long id = perfectParty.getId();
        String phone = perfectParty.getPhone();
        LambdaQueryWrapper<PerfectParty> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectParty::getPhone, phone).ne(PerfectParty::getId, id);
        List<PerfectParty> perfectParty1 = this.perfectPartyMapper.selectList(wrapper);
        if (!perfectParty1.isEmpty()) {
            return "该手机号码以绑定用户信息，请重新操作！";
        } else {
            String name = perfectParty.getName();
            String race = perfectParty.getRace();
            String birthTime = perfectParty.getBirthTime();
            String stateId = perfectParty.getUserState();
            String gender = perfectParty.getGender();
            String category = perfectParty.getCategory();
            if (null != category && !category.isEmpty()) {
                String applyJoinDate = perfectParty.getApplyJoinDate();
                String s3 = Util.dateTest(applyJoinDate);
                String joinDate = perfectParty.getJoinDate();
                String s4 = Util.dateTest(joinDate);
                String formalDate = perfectParty.getFormalDate();
                String s5 = Util.dateTest(formalDate);
                if ("时间符合规范".equals(s3) && "时间符合规范".equals(s4) && "时间符合规范".equals(s5)) {
                    if (null != gender && !gender.isEmpty()) {
                        if (null != race && !race.isEmpty()) {
                            if (null != stateId && !stateId.isEmpty()) {
                                String s6 = Util.dateTest(birthTime);
                                if (!"时间符合规范".equals(s6)) {
                                    return "时间不能为空或格式不符合规范";
                                } else {
                                    String s = Util.nameTest(name);
                                    if (!"姓名检验合格".equals(s)) {
                                        return s;
                                    } else {
                                        String s1 = Util.phoneTest(phone);
                                        if (!"手机号码检验合格".equals(s1)) {
                                            return s1;
                                        } else {
                                            String cardId = perfectParty.getCardId();
                                            if (null != cardId && !cardId.isEmpty()) {
                                                String s2 = Util.identityTest(cardId);
                                                if ("身份证号码不符合规范".equals(s2)) {
                                                    return s2;
                                                }
                                            }

                                            String address = perfectParty.getAddress();
                                            if (null != address && address.length() > 85) {
                                                return "地址长度超出界限";
                                            } else {
                                                String nationality = perfectParty.getNationality();
                                                if (null != nationality && nationality.length() > 85) {
                                                    return "籍贯长度超出界限";
                                                } else {
                                                    this.perfectPartyMapper.updateById(perfectParty);
                                                    log.info("更新党员基本信息成功！ {}", perfectParty);
                                                    return "更新成功";
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                return "党员状态不能为空";
                            }
                        } else {
                            return "民族不能为空";
                        }
                    } else {
                        return "性别不能为空";
                    }
                } else {
                    return "时间不能为空或格式不符合规范";
                }
            } else {
                return "人员类别不能为空";
            }
        }
    }

    @Transactional
    public String perfectPartyRemove(List<String> idList) {
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectParty perfectParty = this.perfectPartyMapper.selectById(id);
                if (null == perfectParty) {
                    return "未发现该党员基本信息";
                }

                this.perfectPartyMapper.deleteById(id);
                log.info("删除党员基本信息成功！ {}", id);
            }

            return "删除成功";
        } else {
            return "提交参数异常！";
        }
    }
}

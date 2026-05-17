//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.mapper.PerfectPartyDayMapper;
import com.ruoyi.web.mapper.PerfectPartyDayPartyMapper;
import com.ruoyi.web.mapper.PerfectPartyMapper;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.pojo.PerfectPartyDay;
import com.ruoyi.web.pojo.PerfectPartyDayParty;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import com.ruoyi.web.service.IPerfectPartyDayService;
import com.ruoyi.web.util.Util;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

@Service
public class PerfectPartyDayServiceImpl extends ServiceImpl<PerfectPartyDayMapper, PerfectPartyDay> implements IPerfectPartyDayService {
    private static final Logger log = LoggerFactory.getLogger(PerfectPartyDayServiceImpl.class);
    @Autowired
    private PerfectPartyDayMapper perfectPartyDayMapper;
    @Autowired
    private PerfectPartyMapper perfectPartyMapper;
    @Autowired
    private PerfectPartyDayPartyMapper perfectPartyDayPartyMapper;

    public List<PerfectPartyDay> perfectMeetingSelect(String word) {
        LambdaQueryWrapper<PerfectPartyDay> wrapper = new LambdaQueryWrapper<>();
        if (!"".equals(word) && null != word) {
            wrapper.like(PerfectPartyDay::getCatalogue, word).or().like(PerfectPartyDay::getTheme, word).or().like(PerfectPartyDay::getAddress, word);
        }

        List<PerfectPartyDay> perfectPartyDays = this.perfectPartyDayMapper.selectList(wrapper);
        if (perfectPartyDays.isEmpty()) {
            return perfectPartyDays;
        } else {
            LambdaQueryWrapper<PerfectParty> wrapperP = new LambdaQueryWrapper<>();
            List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapperP);
            for(PerfectPartyDay perfectPartyDay : perfectPartyDays) {
                Long id = perfectPartyDay.getId();
                String personnel = perfectPartyDay.getPersonnel();
                if ("0".equals(personnel)) {
                    if (!perfectParties.isEmpty()) {
                        perfectPartyDay.setPartyList(perfectParties);
                    }

                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper2 = new LambdaQueryWrapper<>();
                    wrapper2.eq(PerfectPartyDayParty::getHostState, 0).eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                    List<PerfectPartyDayParty> perfectPartyDayParties = this.perfectPartyDayPartyMapper.selectList(wrapper2);
                    if (!CollectionUtils.isEmpty(perfectPartyDayParties)) {
                        Set<String> collect = perfectPartyDayParties.stream().map(PerfectPartyDayParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapper3 = new LambdaQueryWrapper<>();
                        wrapper3.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartyList = this.perfectPartyMapper.selectList(wrapper3);
                        perfectPartyDay.setHostIdList(perfectPartyList);
                    }

                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper4 = new LambdaQueryWrapper<>();
                    wrapper4.eq(PerfectPartyDayParty::getRecordState, 0).eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                    List<PerfectPartyDayParty> perfectPartyDayPartiesP = this.perfectPartyDayPartyMapper.selectList(wrapper4);
                    if (!CollectionUtils.isEmpty(perfectPartyDayPartiesP)) {
                        Set<String> collect = perfectPartyDayPartiesP.stream().map(PerfectPartyDayParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapper5 = new LambdaQueryWrapper<>();
                        wrapper5.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartyList = this.perfectPartyMapper.selectList(wrapper5);
                        perfectPartyDay.setRecordIdList(perfectPartyList);
                    }
                } else if ("1".equals(personnel)) {
                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper1 = new LambdaQueryWrapper<>();
                    wrapper1.eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                    List<PerfectPartyDayParty> perfectPartyDayParties = this.perfectPartyDayPartyMapper.selectList(wrapper1);
                    if (!perfectPartyDayParties.isEmpty()) {
                        Set<String> collect = perfectPartyDayParties.stream().map(PerfectPartyDayParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        if (!CollectionUtils.isEmpty(collect)) {
                            LambdaQueryWrapper<PerfectParty> wrapper2 = new LambdaQueryWrapper<>();
                            wrapper2.in(PerfectParty::getId, id);
                            List<PerfectParty> perfectPartiesP = perfectPartyMapper.selectList(wrapper2);
                            perfectPartyDay.setPartyList(perfectPartiesP);
                        }
                    }

                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper2 = new LambdaQueryWrapper<>();
                    wrapper2.eq(PerfectPartyDayParty::getHostState, 0).eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                    List<PerfectPartyDayParty> perfectPartyDayPartiesQ = perfectPartyDayPartyMapper.selectList(wrapper2);
                    if (!CollectionUtils.isEmpty(perfectPartyDayPartiesQ)) {
                        Set<String> collect = perfectPartyDayPartiesQ.stream().map(PerfectPartyDayParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapper3 = new LambdaQueryWrapper<>();
                        wrapper3.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartyList = this.perfectPartyMapper.selectList(wrapper3);
                        perfectPartyDay.setHostIdList(perfectPartyList);
                    }

                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper4 = new LambdaQueryWrapper<>();
                    wrapper4.eq(PerfectPartyDayParty::getRecordState, 0).eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                    List<PerfectPartyDayParty> perfectPartyDayPartiesR = perfectPartyDayPartyMapper.selectList(wrapper4);
                    if (CollectionUtils.isEmpty(perfectPartyDayPartiesR)) {
                        Set<String> collect = perfectPartyDayPartiesQ.stream().map(PerfectPartyDayParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapper5 = new LambdaQueryWrapper<>();
                        wrapper5.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartyList = this.perfectPartyMapper.selectList(wrapper5);
                        perfectPartyDay.setRecordIdList(perfectPartyList);
                    }
                }
            }

            return perfectPartyDays.stream().sorted(Comparator.comparing(PerfectPartyDay::getCreateTime).reversed()).collect(Collectors.toList());
        }
    }

    @Transactional
    public String perfectMeetingAdd(PerfectPartyDay perfectPartyDay) {
        String catalogue = perfectPartyDay.getCatalogue();
        String s = Util.stringTest(catalogue);
        if (!"长度符合规范".equals(s)) {
            return "栏目" + s;
        } else {
            String address = perfectPartyDay.getAddress();
            String s1 = Util.stringTest(address);
            if (!"长度符合规范".equals(s1)) {
                return "地点" + s1;
            } else {
                String theme = perfectPartyDay.getTheme();
                String s2 = Util.stringTest(theme);
                if (!"长度符合规范".equals(s2)) {
                    return "主题" + s2;
                } else {
                    String meetingDate = perfectPartyDay.getMeetingDate();
                    String s3 = Util.dateTest(meetingDate);
                    if (!"时间符合规范".equals(s3)) {
                        return "开会时间" + s2;
                    } else {
                        LambdaQueryWrapper<PerfectPartyDay> wrapper = new LambdaQueryWrapper<>();
                        wrapper.eq(PerfectPartyDay::getCatalogue, catalogue);
                        wrapper.eq(PerfectPartyDay::getAddress, address);
                        wrapper.eq(PerfectPartyDay::getTheme, theme);
                        wrapper.eq(PerfectPartyDay::getMeetingDate, meetingDate);
                        List<PerfectPartyDay> perfectPartyDays = this.perfectPartyDayMapper.selectList(wrapper);
                        if (!perfectPartyDays.isEmpty()) {
                            return catalogue + "，" + address + "，" + theme + "，" + meetingDate + "的会议已存在，请重新操作";
                        } else {
                            String requirement = perfectPartyDay.getRequirement();
                            if (null != requirement && requirement.length() > 100) {
                                return "要求长度不符合规范";
                            } else {
                                String content = perfectPartyDay.getContent();
                                if (content != null && 20000 < content.length()) {
                                    return "内容长度不符合规范";
                                } else {
                                    List<PerfectParty> hostIdList = perfectPartyDay.getHostIdList();
                                    if (hostIdList.isEmpty()) {
                                        return "主持人不能为空";
                                    } else {
                                        List<PerfectParty> recordIdList = perfectPartyDay.getRecordIdList();
                                        if (recordIdList.isEmpty()) {
                                            return "记录人不能为空";
                                        } else {
                                            List<PerfectParty> partyList = perfectPartyDay.getPartyList();
                                            if (partyList.isEmpty()) {
                                                perfectPartyDay.setPersonnel("0");
                                            } else {
                                                perfectPartyDay.setPersonnel("1");
                                            }

                                            this.perfectPartyDayMapper.insert(perfectPartyDay);
                                            log.info("主题党日会议添加成功 {}", perfectPartyDay);
                                            Long perfectPartyDayId = perfectPartyDay.getId();
                                            if (partyList.isEmpty()) {
                                                LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                                                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                                                if (!perfectParties.isEmpty()) {
                                                    for(PerfectParty perfectParty : perfectParties) {
                                                        PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                        Long perfectPartyId = perfectParty.getId();
                                                        perfectPartyDayParty.setHostState(1);
                                                        perfectPartyDayParty.setRecordState(1);

                                                        for(PerfectParty perfectParty1 : hostIdList) {
                                                            Long id = perfectParty1.getId();
                                                            if (perfectPartyId.equals(id)) {
                                                                perfectPartyDayParty.setHostState(0);
                                                            }
                                                        }

                                                        for(PerfectParty perfectParty2 : recordIdList) {
                                                            Long id = perfectParty2.getId();
                                                            if (perfectPartyId.equals(id)) {
                                                                perfectPartyDayParty.setRecordState(0);
                                                            }
                                                        }

                                                        perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(perfectPartyDayId));
                                                        perfectPartyDayParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                        this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                        log.info("主题党日参会人员记录添加成功 {}", perfectPartyDayParty);
                                                    }
                                                }
                                            } else {
                                                for(PerfectParty perfectParty : partyList) {
                                                    PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                    Long perfectPartyId = perfectParty.getId();
                                                    perfectPartyDayParty.setHostState(1);
                                                    perfectPartyDayParty.setRecordState(1);
                                                    perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(perfectPartyDayId));
                                                    perfectPartyDayParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                    log.info("主题党日人员记录添加成功 {}", perfectPartyDayParty);
                                                }

                                                for(PerfectParty perfectParty1 : hostIdList) {
                                                    Long id = perfectParty1.getId();
                                                    PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                    perfectPartyDayParty.setHostState(0);
                                                    perfectPartyDayParty.setRecordState(1);
                                                    perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(perfectPartyDayId));
                                                    perfectPartyDayParty.setPerfectPartyId(String.valueOf(id));
                                                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper1 = new LambdaQueryWrapper<>();
                                                    wrapper1.eq(PerfectPartyDayParty::getPerfectPartyId, id).eq(PerfectPartyDayParty::getPerfectPartyDayId, perfectPartyDayId);
                                                    List<PerfectPartyDayParty> perfectPartyDayPartys = this.perfectPartyDayPartyMapper.selectList(wrapper1);
                                                    if (perfectPartyDayPartys.isEmpty()) {
                                                        this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                    } else {
                                                        for(PerfectPartyDayParty perfectPartyDayParty1 : perfectPartyDayPartys) {
                                                            perfectPartyDayParty1.setHostState(0);
                                                            this.perfectPartyDayPartyMapper.updateById(perfectPartyDayParty1);
                                                        }
                                                    }
                                                }

                                                for(PerfectParty perfectParty2 : recordIdList) {
                                                    Long id = perfectParty2.getId();
                                                    PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                    perfectPartyDayParty.setHostState(1);
                                                    perfectPartyDayParty.setRecordState(0);
                                                    perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(perfectPartyDayId));
                                                    perfectPartyDayParty.setPerfectPartyId(String.valueOf(id));
                                                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper1 = new LambdaQueryWrapper<>();
                                                    wrapper1.eq(PerfectPartyDayParty::getPerfectPartyId, id).eq(PerfectPartyDayParty::getPerfectPartyDayId, perfectPartyDayId);
                                                    List<PerfectPartyDayParty> perfectPartyDayPartys = this.perfectPartyDayPartyMapper.selectList(wrapper1);
                                                    if (perfectPartyDayPartys.isEmpty()) {
                                                        this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                    } else {
                                                        for(PerfectPartyDayParty perfectPartyDayParty1 : perfectPartyDayPartys) {
                                                            perfectPartyDayParty1.setRecordState(0);
                                                            this.perfectPartyDayPartyMapper.updateById(perfectPartyDayParty1);
                                                        }
                                                    }
                                                }
                                            }

                                            return "新增成功";
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public PerfectPartyDay perfectMeetingGetInfo(List<String> idList) {
        List<String> list = new ArrayList<>();
        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        PerfectPartyDay perfectPartyDay = new PerfectPartyDay();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                perfectPartyDay = this.perfectPartyDayMapper.selectById(id);
                LambdaQueryWrapper<PerfectPartyDayParty> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(PerfectPartyDayParty::getPerfectPartyDayId, id);

                for(PerfectPartyDayParty perfectPartyDayParty : this.perfectPartyDayPartyMapper.selectList(wrapper)) {
                    String perfectPartyId = perfectPartyDayParty.getPerfectPartyId();
                    list.add(perfectPartyId);
                    int hostState = perfectPartyDayParty.getHostState();
                    if (hostState == 0) {
                        list1.add(perfectPartyId);
                    }

                    int recordState = perfectPartyDayParty.getRecordState();
                    if (recordState == 0) {
                        list2.add(perfectPartyId);
                    }
                }

                LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                wrapper1.in(PerfectParty::getId, list);
                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                perfectPartyDay.setPartyList(perfectParties);
                LambdaQueryWrapper<PerfectParty> wrapper2 = new LambdaQueryWrapper<>();
                wrapper2.in(PerfectParty::getId, list1);
                List<PerfectParty> perfectParties1 = this.perfectPartyMapper.selectList(wrapper2);
                perfectPartyDay.setHostIdList(perfectParties1);
                LambdaQueryWrapper<PerfectParty> wrapper3 = new LambdaQueryWrapper<>();
                wrapper3.in(PerfectParty::getId, list2);
                List<PerfectParty> perfectParties2 = this.perfectPartyMapper.selectList(wrapper3);
                perfectPartyDay.setRecordIdList(perfectParties2);
                List<FileUploadVo> fileUploadVos = SetFilePathCommon.setPathVo(perfectPartyDay.getFile());
                perfectPartyDay.setFilePath(fileUploadVos);
            }
        }

        return perfectPartyDay;
    }

    @Transactional
    public String perfectMeetingUpdate(PerfectPartyDay perfectPartyDay) {
        Long id = perfectPartyDay.getId();
        String catalogue = perfectPartyDay.getCatalogue();
        String s = Util.stringTest(catalogue);
        if (!"长度符合规范".equals(s)) {
            return "栏目" + s;
        } else {
            String address = perfectPartyDay.getAddress();
            String s1 = Util.stringTest(address);
            if (!"长度符合规范".equals(s1)) {
                return "地点" + s1;
            } else {
                String theme = perfectPartyDay.getTheme();
                String s2 = Util.stringTest(theme);
                if (!"长度符合规范".equals(s2)) {
                    return "主题" + s2;
                } else {
                    String meetingDate = perfectPartyDay.getMeetingDate();
                    String s3 = Util.dateTest(meetingDate);
                    if (!"时间符合规范".equals(s3)) {
                        return "开会时间" + s2;
                    } else {
                        LambdaQueryWrapper<PerfectPartyDay> wrapper = new LambdaQueryWrapper<>();
                        wrapper.eq(PerfectPartyDay::getCatalogue, catalogue);
                        wrapper.eq(PerfectPartyDay::getAddress, address);
                        wrapper.eq(PerfectPartyDay::getTheme, theme);
                        wrapper.eq(PerfectPartyDay::getMeetingDate, meetingDate);
                        wrapper.ne(PerfectPartyDay::getId, id);
                        List<PerfectPartyDay> perfectPartyDays = this.perfectPartyDayMapper.selectList(wrapper);
                        if (!perfectPartyDays.isEmpty()) {
                            return catalogue + "，" + address + "，" + theme + "，" + meetingDate + "的会议已存在，请重新操作";
                        } else {
                            String requirement = perfectPartyDay.getRequirement();
                            if ((null != requirement) && (requirement.length() > 100)) {
                                return "要求长度不符合规范";
                            } else {
                                String content = perfectPartyDay.getContent();
                                if (content != null && 20000 < content.length()) {
                                    return "内容长度不符合规范";
                                } else {
                                    List<PerfectParty> hostIdList = perfectPartyDay.getHostIdList();
                                    if (hostIdList.isEmpty()) {
                                        return "主持人不能为空";
                                    } else {
                                        List<PerfectParty> recordIdList = perfectPartyDay.getRecordIdList();
                                        if (recordIdList.isEmpty()) {
                                            return "记录人不能为空";
                                        } else {
                                            List<PerfectParty> partyList = perfectPartyDay.getPartyList();
                                            if (partyList.isEmpty()) {
                                                perfectPartyDay.setPersonnel("0");
                                            } else {
                                                perfectPartyDay.setPersonnel("1");
                                            }

                                            this.perfectPartyDayMapper.updateById(perfectPartyDay);
                                            log.info("主题党日会议添加成功 {}", perfectPartyDay);
                                            LambdaQueryWrapper<PerfectPartyDayParty> wrapper1 = new LambdaQueryWrapper<>();
                                            wrapper1.eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                                            this.perfectPartyDayPartyMapper.delete(wrapper1);
                                            if (partyList.isEmpty()) {
                                                LambdaQueryWrapper<PerfectParty> wrapper2 = new LambdaQueryWrapper<>();
                                                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper2);
                                                if (!perfectParties.isEmpty()) {
                                                    for(PerfectParty perfectParty : perfectParties) {
                                                        PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                        Long perfectPartyId = perfectParty.getId();
                                                        perfectPartyDayParty.setHostState(1);
                                                        perfectPartyDayParty.setRecordState(1);

                                                        for(PerfectParty perfectParty1 : hostIdList) {
                                                            Long id1 = perfectParty1.getId();
                                                            if (perfectPartyId.equals(id1)) {
                                                                perfectPartyDayParty.setHostState(0);
                                                            }
                                                        }

                                                        for(PerfectParty perfectParty2 : recordIdList) {
                                                            Long id1 = perfectParty2.getId();
                                                            if (perfectPartyId.equals(id1)) {
                                                                perfectPartyDayParty.setRecordState(0);
                                                            }
                                                        }

                                                        perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(id));
                                                        perfectPartyDayParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                        this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                        log.info("主题党日参会人员记录添加成功 {}", perfectPartyDayParty);
                                                    }
                                                }
                                            } else {
                                                for(PerfectParty perfectParty : partyList) {
                                                    PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                    Long perfectPartyId = perfectParty.getId();
                                                    perfectPartyDayParty.setHostState(1);
                                                    perfectPartyDayParty.setRecordState(1);
                                                    perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(id));
                                                    perfectPartyDayParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                    log.info("主题党日人员记录添加成功 {}", perfectPartyDayParty);
                                                }

                                                for(PerfectParty perfectParty1 : hostIdList) {
                                                    Long perfectPartyId = perfectParty1.getId();
                                                    PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                    perfectPartyDayParty.setHostState(0);
                                                    perfectPartyDayParty.setRecordState(1);
                                                    perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(id));
                                                    perfectPartyDayParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper2 = new LambdaQueryWrapper<>();
                                                    wrapper2.eq(PerfectPartyDayParty::getPerfectPartyId, perfectPartyId).eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                                                    List<PerfectPartyDayParty> perfectPartyDayPartys = this.perfectPartyDayPartyMapper.selectList(wrapper2);
                                                    if (perfectPartyDayPartys.isEmpty()) {
                                                        this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                    } else {
                                                        for(PerfectPartyDayParty perfectPartyDayParty1 : perfectPartyDayPartys) {
                                                            perfectPartyDayParty1.setHostState(0);
                                                            this.perfectPartyDayPartyMapper.updateById(perfectPartyDayParty1);
                                                        }
                                                    }
                                                }

                                                for(PerfectParty perfectParty2 : recordIdList) {
                                                    Long perfectPartyId = perfectParty2.getId();
                                                    PerfectPartyDayParty perfectPartyDayParty = new PerfectPartyDayParty();
                                                    perfectPartyDayParty.setHostState(1);
                                                    perfectPartyDayParty.setRecordState(0);
                                                    perfectPartyDayParty.setPerfectPartyDayId(String.valueOf(id));
                                                    perfectPartyDayParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    LambdaQueryWrapper<PerfectPartyDayParty> wrapper2 = new LambdaQueryWrapper<>();
                                                    wrapper2.eq(PerfectPartyDayParty::getPerfectPartyId, perfectPartyId).eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                                                    List<PerfectPartyDayParty> perfectPartyDayPartys = this.perfectPartyDayPartyMapper.selectList(wrapper2);
                                                    if (perfectPartyDayPartys.isEmpty()) {
                                                        this.perfectPartyDayPartyMapper.insert(perfectPartyDayParty);
                                                    } else {
                                                        for(PerfectPartyDayParty perfectPartyDayParty1 : perfectPartyDayPartys) {
                                                            perfectPartyDayParty1.setRecordState(0);
                                                            this.perfectPartyDayPartyMapper.updateById(perfectPartyDayParty1);
                                                        }
                                                    }
                                                }
                                            }

                                            return "更新成功";
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Transactional
    public String perfectMeetingRemove(List<String> idList) {
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectPartyDay perfectPartyDay = this.perfectPartyDayMapper.selectById(id);
                if (null == perfectPartyDay) {
                    return "未发现该会议的信息";
                }

                LambdaQueryWrapper<PerfectPartyDayParty> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(PerfectPartyDayParty::getPerfectPartyDayId, id);
                this.perfectPartyDayPartyMapper.delete(wrapper);
                this.perfectPartyDayMapper.deleteById(id);
                log.info("会议删除成功！ {}", id);
            }

            return "删除成功";
        } else {
            return "提交的参数异常";
        }
    }
}

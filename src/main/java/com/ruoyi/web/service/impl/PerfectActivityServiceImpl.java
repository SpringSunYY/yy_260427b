//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.mapper.PerfectActivityMapper;
import com.ruoyi.web.mapper.PerfectActivityPartyMapper;
import com.ruoyi.web.mapper.PerfectPartyMapper;
import com.ruoyi.web.pojo.PerfectActivity;
import com.ruoyi.web.pojo.PerfectActivityParty;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import com.ruoyi.web.service.IPerfectActivityService;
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
public class PerfectActivityServiceImpl extends ServiceImpl<PerfectActivityMapper, PerfectActivity> implements IPerfectActivityService {

    private static final Logger log = LoggerFactory.getLogger(PerfectActivityServiceImpl.class);
    
    @Autowired
    private PerfectActivityMapper perfectActivityMapper;
    
    @Autowired
    private PerfectPartyMapper perfectPartyMapper;
    
    @Autowired
    private PerfectActivityPartyMapper perfectActivityPartyMapper;

    public List<PerfectActivity> perfectMeetingSelect(String word) {
        LambdaQueryWrapper<PerfectActivity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(word)) {
            wrapper.like(PerfectActivity::getCatalogue, word).or()
                    .like(PerfectActivity::getTheme, word).or()
                    .like(PerfectActivity::getAddress, word);
        }

        List<PerfectActivity> perfectActivities = this.perfectActivityMapper.selectList(wrapper);
        if (perfectActivities.isEmpty()) {
            return perfectActivities;
        } else {
            LambdaQueryWrapper<PerfectParty> wrapperP = new LambdaQueryWrapper<>();
            List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapperP);
            for(PerfectActivity perfectActivity : perfectActivities) {
                Long id = perfectActivity.getId();
                String personnel = perfectActivity.getPersonnel();
                if ("0".equals(personnel)) {
                    if (!CollectionUtils.isEmpty(perfectParties)) {
                        perfectActivity.setPartyList(perfectParties);
                    }

                    LambdaQueryWrapper<PerfectActivityParty> wrapper2 = new LambdaQueryWrapper<>();
                    wrapper2.eq(PerfectActivityParty::getHostState, 0).eq(PerfectActivityParty::getPerfectActivityId, id);
                    List<PerfectActivityParty> perfectActivityPartiesP = perfectActivityPartyMapper.selectList(wrapper2);
                    if (!CollectionUtils.isEmpty(perfectActivityPartiesP)) {
                        Set<String> collect = perfectActivityPartiesP.stream().map(PerfectActivityParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapper3 = new LambdaQueryWrapper<>();
                        wrapper3.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartiesP = perfectPartyMapper.selectList(wrapper3);
                        perfectActivity.setHostIdList(perfectPartiesP);
                    }

                    LambdaQueryWrapper<PerfectActivityParty> wrapper4 = new LambdaQueryWrapper<>();
                    wrapper2.eq(PerfectActivityParty::getRecordState, 0).eq(PerfectActivityParty::getPerfectActivityId, id);
                    List<PerfectActivityParty> perfectActivityPartiesQ = perfectActivityPartyMapper.selectList(wrapper4);
                    if (!CollectionUtils.isEmpty(perfectActivityPartiesQ)) {
                        Set<String> collect = perfectActivityPartiesQ.stream().map(PerfectActivityParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapper5 = new LambdaQueryWrapper<>();
                        wrapper5.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartiesQ = perfectPartyMapper.selectList(wrapper5);
                        perfectActivity.setRecordIdList(perfectPartiesQ);
                    }
                } else if ("1".equals(personnel)) {
                    LambdaQueryWrapper<PerfectActivityParty> wrapper1 = new LambdaQueryWrapper<>();
                    wrapper1.eq(PerfectActivityParty::getPerfectActivityId, id);
                    List<PerfectActivityParty> perfectActivityPartiesA = this.perfectActivityPartyMapper.selectList(wrapper1);
                    if (!CollectionUtils.isEmpty(perfectActivityPartiesA)) {
                        Set<String> collect = perfectActivityPartiesA.stream().map(PerfectActivityParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapperA = new LambdaQueryWrapper<>();
                        wrapperA.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartiesA = perfectPartyMapper.selectList(wrapperA);
                        perfectActivity.setPartyList(perfectPartiesA);
                    }

                    LambdaQueryWrapper<PerfectActivityParty> wrapper2 = new LambdaQueryWrapper<>();
                    wrapper2.eq(PerfectActivityParty::getHostState, 0).eq(PerfectActivityParty::getPerfectActivityId, id);
                    List<PerfectActivityParty> perfectActivityPartiesB = perfectActivityPartyMapper.selectList(wrapper2);
                    if (!CollectionUtils.isEmpty(perfectActivityPartiesB)) {
                        Set<String> collect = perfectActivityPartiesB.stream().map(PerfectActivityParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapperB = new LambdaQueryWrapper<>();
                        wrapperB.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartiesB = perfectPartyMapper.selectList(wrapperB);
                        perfectActivity.setHostIdList(perfectPartiesB);
                    }

                    LambdaQueryWrapper<PerfectActivityParty> wrapper3 = new LambdaQueryWrapper<>();
                    wrapper3.eq(PerfectActivityParty::getRecordState, 0).eq(PerfectActivityParty::getPerfectActivityId, id);
                    List<PerfectActivityParty> perfectActivityPartiesC = perfectActivityPartyMapper.selectList(wrapper3);
                    if (!CollectionUtils.isEmpty(perfectActivityPartiesC)) {
                        Set<String> collect = perfectActivityPartiesC.stream().map(PerfectActivityParty::getPerfectPartyId).filter(StringUtils::hasText).collect(Collectors.toSet());
                        LambdaQueryWrapper<PerfectParty> wrapperC = new LambdaQueryWrapper<>();
                        wrapperC.in(PerfectParty::getId, collect);
                        List<PerfectParty> perfectPartiesC = perfectPartyMapper.selectList(wrapperC);

                        perfectActivity.setRecordIdList(perfectPartiesC);
                    }
                }
            }

            return perfectActivities.stream().sorted(Comparator.comparing(PerfectActivity::getCreateTime).reversed()).collect(Collectors.toList());
        }
    }

    @Transactional
    public String perfectMeetingAdd(PerfectActivity perfectActivity) {
        String catalogue = perfectActivity.getCatalogue();
        String s = Util.stringTest(catalogue);
        if (!"长度符合规范".equals(s)) {
            return "活动" + s;
        } else {
            String address = perfectActivity.getAddress();
            String s1 = Util.stringTest(address);
            if (!"长度符合规范".equals(s1)) {
                return "地点" + s1;
            } else {
                String theme = perfectActivity.getTheme();
                String s2 = Util.stringTest(theme);
                if (!"长度符合规范".equals(s2)) {
                    return "主题" + s2;
                } else {
                    String meetingDate = perfectActivity.getMeetingDate();
                    String s3 = Util.dateTest(meetingDate);
                    if (!"时间符合规范".equals(s3)) {
                        return "开会时间" + s2;
                    } else {
                        LambdaQueryWrapper<PerfectActivity> wrapper = new LambdaQueryWrapper<>();
                        wrapper.eq(PerfectActivity::getCatalogue, catalogue);
                        wrapper.eq(PerfectActivity::getAddress, address);
                        wrapper.eq(PerfectActivity::getTheme, theme);
                        wrapper.eq(PerfectActivity::getMeetingDate, meetingDate);
                        List<PerfectActivity> perfectActivities = this.perfectActivityMapper.selectList(wrapper);
                        if (!perfectActivities.isEmpty()) {
                            return catalogue + "，" + address + "，" + theme + "，" + meetingDate + "的活动已存在，请重新操作";
                        } else {
                            String requirement = perfectActivity.getRequirement();
                            if (null != requirement && requirement.length() > 85) {
                                return "要求长度不符合规范";
                            } else {
                                String content = perfectActivity.getContent();
                                if (content != null && 85 < content.length()) {
                                    return "内容长度不符合规范";
                                } else {
                                    List<PerfectParty> hostIdList = perfectActivity.getHostIdList();
                                    if (hostIdList.isEmpty()) {
                                        return "主持人不能为空";
                                    } else {
                                        List<PerfectParty> recordIdList = perfectActivity.getRecordIdList();
                                        if (recordIdList.isEmpty()) {
                                            return "记录人不能为空";
                                        } else {
                                            List<PerfectParty> partyList = perfectActivity.getPartyList();
                                            if (partyList.isEmpty()) {
                                                perfectActivity.setPersonnel("0");
                                            } else {
                                                perfectActivity.setPersonnel("1");
                                            }

                                            this.perfectActivityMapper.insert(perfectActivity);
                                            log.info("特色活动添加成功 {}", perfectActivity);
                                            Long perfectMeetingId = perfectActivity.getId();
                                            if (partyList.isEmpty()) {
                                                LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                                                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                                                if (!perfectParties.isEmpty()) {
                                                    for(PerfectParty perfectParty : perfectParties) {
                                                        PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                        Long perfectPartyId = perfectParty.getId();
                                                        perfectActivityParty.setHostState(1);
                                                        perfectActivityParty.setRecordState(1);

                                                        for(PerfectParty perfectParty1 : hostIdList) {
                                                            Long id = perfectParty1.getId();
                                                            if (perfectPartyId.equals(id)) {
                                                                perfectActivityParty.setHostState(0);
                                                            }
                                                        }

                                                        for(PerfectParty perfectParty2 : recordIdList) {
                                                            Long id = perfectParty2.getId();
                                                            if (perfectPartyId.equals(id)) {
                                                                perfectActivityParty.setRecordState(0);
                                                            }
                                                        }

                                                        perfectActivityParty.setPerfectActivityId(String.valueOf(perfectMeetingId));
                                                        perfectActivityParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                        this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                        log.info("特色活动参会人员记录添加成功 {}", perfectActivityParty);
                                                    }
                                                }
                                            } else {
                                                for(PerfectParty perfectParty : partyList) {
                                                    PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                    Long perfectPartyId = perfectParty.getId();
                                                    perfectActivityParty.setHostState(1);
                                                    perfectActivityParty.setRecordState(1);
                                                    perfectActivityParty.setPerfectActivityId(String.valueOf(perfectMeetingId));
                                                    perfectActivityParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                    log.info("特色活动参会人员记录添加成功 {}", perfectActivityParty);
                                                }

                                                for(PerfectParty perfectParty1 : hostIdList) {
                                                    Long id = perfectParty1.getId();
                                                    PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                    perfectActivityParty.setHostState(0);
                                                    perfectActivityParty.setRecordState(1);
                                                    perfectActivityParty.setPerfectActivityId(String.valueOf(perfectMeetingId));
                                                    perfectActivityParty.setPerfectPartyId(String.valueOf(id));
                                                    LambdaQueryWrapper<PerfectActivityParty> wrapper1 = new LambdaQueryWrapper<>();
                                                    wrapper1.eq(PerfectActivityParty::getPerfectPartyId, id).eq(PerfectActivityParty::getPerfectActivityId, perfectMeetingId);
                                                    List<PerfectActivityParty> perfectActivityParties = this.perfectActivityPartyMapper.selectList(wrapper1);
                                                    if (perfectActivityParties.isEmpty()) {
                                                        this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                    } else {
                                                        for(PerfectActivityParty perfectActivityParty1 : perfectActivityParties) {
                                                            perfectActivityParty1.setHostState(0);
                                                            this.perfectActivityPartyMapper.updateById(perfectActivityParty1);
                                                        }
                                                    }
                                                }

                                                for(PerfectParty perfectParty2 : recordIdList) {
                                                    Long id = perfectParty2.getId();
                                                    PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                    perfectActivityParty.setHostState(1);
                                                    perfectActivityParty.setRecordState(0);
                                                    perfectActivityParty.setPerfectActivityId(String.valueOf(perfectMeetingId));
                                                    perfectActivityParty.setPerfectPartyId(String.valueOf(id));
                                                    LambdaQueryWrapper<PerfectActivityParty> wrapper1 = new LambdaQueryWrapper<>();
                                                    wrapper1.eq(PerfectActivityParty::getPerfectPartyId, id).eq(PerfectActivityParty::getPerfectActivityId, perfectMeetingId);
                                                    List<PerfectActivityParty> perfectActivityParties = this.perfectActivityPartyMapper.selectList(wrapper1);
                                                    if (perfectActivityParties.isEmpty()) {
                                                        this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                    } else {
                                                        for(PerfectActivityParty perfectActivityParty1 : perfectActivityParties) {
                                                            perfectActivityParty1.setRecordState(0);
                                                            this.perfectActivityPartyMapper.updateById(perfectActivityParty1);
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

    public PerfectActivity perfectMeetingGetInfo(List<String> idList) {
        List<String> list = new ArrayList<>();
        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        PerfectActivity perfectActivity = new PerfectActivity();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                perfectActivity = this.perfectActivityMapper.selectById(id);
                LambdaQueryWrapper<PerfectActivityParty> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(PerfectActivityParty::getPerfectActivityId, id);

                for(PerfectActivityParty perfectActivityParty : this.perfectActivityPartyMapper.selectList(wrapper)) {
                    String perfectPartyId = perfectActivityParty.getPerfectPartyId();
                    list.add(perfectPartyId);
                    int hostState = perfectActivityParty.getHostState();
                    if (hostState == 0) {
                        list1.add(perfectPartyId);
                    }

                    int recordState = perfectActivityParty.getRecordState();
                    if (recordState == 0) {
                        list2.add(perfectPartyId);
                    }
                }

                LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                wrapper1.in(PerfectParty::getId, list);
                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                perfectActivity.setPartyList(perfectParties);
                LambdaQueryWrapper<PerfectParty> wrapper2 = new LambdaQueryWrapper<>();
                wrapper2.in(PerfectParty::getId, list1);
                List<PerfectParty> perfectParties1 = this.perfectPartyMapper.selectList(wrapper2);
                perfectActivity.setHostIdList(perfectParties1);
                LambdaQueryWrapper<PerfectParty> wrapper3 = new LambdaQueryWrapper<>();
                wrapper3.in(PerfectParty::getId, list2);
                List<PerfectParty> perfectParties2 = this.perfectPartyMapper.selectList(wrapper3);
                perfectActivity.setRecordIdList(perfectParties2);
                List<FileUploadVo> fileUploadVos = SetFilePathCommon.setPathVo(perfectActivity.getFile());
                perfectActivity.setFilePath(fileUploadVos);
            }
        }

        return perfectActivity;
    }

    @Transactional
    public String perfectMeetingUpdate(PerfectActivity perfectActivity) {
        Long id = perfectActivity.getId();
        String catalogue = perfectActivity.getCatalogue();
        String s = Util.stringTest(catalogue);
        if (!"长度符合规范".equals(s)) {
            return "栏目" + s;
        } else {
            String address = perfectActivity.getAddress();
            String s1 = Util.stringTest(address);
            if (!"长度符合规范".equals(s1)) {
                return "地点" + s1;
            } else {
                String theme = perfectActivity.getTheme();
                String s2 = Util.stringTest(theme);
                if (!"长度符合规范".equals(s2)) {
                    return "主题" + s2;
                } else {
                    String meetingDate = perfectActivity.getMeetingDate();
                    String s3 = Util.dateTest(meetingDate);
                    if (!"时间符合规范".equals(s3)) {
                        return "开会时间" + s2;
                    } else {
                        LambdaQueryWrapper<PerfectActivity> wrapper = new LambdaQueryWrapper<>();
                        wrapper.eq(PerfectActivity::getCatalogue, catalogue);
                        wrapper.eq(PerfectActivity::getAddress, address);
                        wrapper.eq(PerfectActivity::getTheme, theme);
                        wrapper.eq(PerfectActivity::getMeetingDate, meetingDate);
                        wrapper.ne(PerfectActivity::getId, id);
                        List<PerfectActivity> perfectActivities = this.perfectActivityMapper.selectList(wrapper);
                        if (!perfectActivities.isEmpty()) {
                            return catalogue + "，" + address + "，" + theme + "，" + meetingDate + "的会议已存在，请重新操作";
                        } else {
                            String requirement = perfectActivity.getRequirement();
                            if (null != requirement && requirement.length() > 100) {
                                return "要求长度不符合规范";
                            } else {
                                String content = perfectActivity.getContent();
                                if (content != null && 2000 < content.length()) {
                                    return "内容长度不符合规范";
                                } else {
                                    List<PerfectParty> hostIdList = perfectActivity.getHostIdList();
                                    if (hostIdList.isEmpty()) {
                                        return "主持人不能为空";
                                    } else {
                                        List<PerfectParty> recordIdList = perfectActivity.getRecordIdList();
                                        if (recordIdList.isEmpty()) {
                                            return "记录人不能为空";
                                        } else {
                                            List<PerfectParty> partyList = perfectActivity.getPartyList();
                                            if (partyList.isEmpty()) {
                                                perfectActivity.setPersonnel("0");
                                            } else {
                                                perfectActivity.setPersonnel("1");
                                            }

                                            this.perfectActivityMapper.updateById(perfectActivity);
                                            log.info("特色活动更新成功 {}", perfectActivity);
                                            LambdaQueryWrapper<PerfectActivityParty> wrapper1 = new LambdaQueryWrapper<>();
                                            wrapper1.eq(PerfectActivityParty::getPerfectActivityId, id);
                                            this.perfectActivityPartyMapper.delete(wrapper1);
                                            if (partyList.isEmpty()) {
                                                LambdaQueryWrapper<PerfectParty> wrapper2 = new LambdaQueryWrapper<>();
                                                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper2);
                                                if (!perfectParties.isEmpty()) {
                                                    for(PerfectParty perfectParty : perfectParties) {
                                                        PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                        Long perfectPartyId = perfectParty.getId();
                                                        perfectActivityParty.setHostState(1);
                                                        perfectActivityParty.setRecordState(1);

                                                        for(PerfectParty perfectParty1 : hostIdList) {
                                                            Long id1 = perfectParty1.getId();
                                                            if (perfectPartyId.equals(id1)) {
                                                                perfectActivityParty.setHostState(0);
                                                            }
                                                        }

                                                        for(PerfectParty perfectParty2 : recordIdList) {
                                                            Long id1 = perfectParty2.getId();
                                                            if (perfectPartyId.equals(id1)) {
                                                                perfectActivityParty.setRecordState(0);
                                                            }
                                                        }

                                                        perfectActivityParty.setPerfectActivityId(String.valueOf(id));
                                                        perfectActivityParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                        this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                        log.info("特色活动参会人员记录添加成功 {}", perfectActivityParty);
                                                    }
                                                }
                                            } else {
                                                for(PerfectParty perfectParty : partyList) {
                                                    PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                    Long perfectPartyId = perfectParty.getId();
                                                    perfectActivityParty.setHostState(1);
                                                    perfectActivityParty.setRecordState(1);
                                                    perfectActivityParty.setPerfectActivityId(String.valueOf(id));
                                                    perfectActivityParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                    log.info("特色活动参会人员记录添加成功 {}", perfectActivityParty);
                                                }

                                                for(PerfectParty perfectParty1 : hostIdList) {
                                                    Long perfectPartyId = perfectParty1.getId();
                                                    PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                    perfectActivityParty.setHostState(0);
                                                    perfectActivityParty.setRecordState(1);
                                                    perfectActivityParty.setPerfectActivityId(String.valueOf(id));
                                                    perfectActivityParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    LambdaQueryWrapper<PerfectActivityParty> wrapper2 = new LambdaQueryWrapper<>();
                                                    wrapper2.eq(PerfectActivityParty::getPerfectPartyId, perfectPartyId)
                                                            .eq(PerfectActivityParty::getPerfectActivityId, id);
                                                    List<PerfectActivityParty> perfectActivityParties = this.perfectActivityPartyMapper.selectList(wrapper2);
                                                    if (perfectActivityParties.isEmpty()) {
                                                        this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                    } else {
                                                        for(PerfectActivityParty perfectActivityParty1 : perfectActivityParties) {
                                                            perfectActivityParty1.setHostState(0);
                                                            this.perfectActivityPartyMapper.updateById(perfectActivityParty1);
                                                        }
                                                    }
                                                }

                                                for(PerfectParty perfectParty2 : recordIdList) {
                                                    Long perfectPartyId = perfectParty2.getId();
                                                    PerfectActivityParty perfectActivityParty = new PerfectActivityParty();
                                                    perfectActivityParty.setHostState(1);
                                                    perfectActivityParty.setRecordState(0);
                                                    perfectActivityParty.setPerfectActivityId(String.valueOf(id));
                                                    perfectActivityParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    LambdaQueryWrapper<PerfectActivityParty> wrapper2 = new LambdaQueryWrapper<>();
                                                    wrapper2.eq(PerfectActivityParty::getPerfectPartyId, perfectPartyId)
                                                            .eq(PerfectActivityParty::getPerfectActivityId, id);
                                                    List<PerfectActivityParty> perfectActivityParties = this.perfectActivityPartyMapper.selectList(wrapper2);
                                                    if (perfectActivityParties.isEmpty()) {
                                                        this.perfectActivityPartyMapper.insert(perfectActivityParty);
                                                    } else {
                                                        for(PerfectActivityParty perfectActivityParty1 : perfectActivityParties) {
                                                            perfectActivityParty1.setRecordState(0);
                                                            this.perfectActivityPartyMapper.updateById(perfectActivityParty1);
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
                PerfectActivity perfectActivity = this.perfectActivityMapper.selectById(id);
                if (null == perfectActivity) {
                    return "未发现该特色活动的信息";
                }

                LambdaQueryWrapper<PerfectActivityParty> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(PerfectActivityParty::getPerfectActivityId, id);
                this.perfectActivityPartyMapper.delete(wrapper);
                this.perfectActivityMapper.deleteById(id);
                log.info("会议删除成功！ {}", id);
            }

            return "删除成功";
        } else {
            return "提交的参数异常";
        }
    }
}

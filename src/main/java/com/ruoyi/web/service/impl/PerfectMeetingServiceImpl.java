//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.mapper.PerfectMeetingMapper;
import com.ruoyi.web.mapper.PerfectMeetingPartyMapper;
import com.ruoyi.web.mapper.PerfectPartyMapper;
import com.ruoyi.web.pojo.PerfectMeeting;
import com.ruoyi.web.pojo.PerfectMeetingParty;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import com.ruoyi.web.service.IPerfectMeetingService;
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
public class PerfectMeetingServiceImpl extends ServiceImpl<PerfectMeetingMapper, PerfectMeeting> implements IPerfectMeetingService {
   
    private static final Logger log = LoggerFactory.getLogger(PerfectMeetingServiceImpl.class);
   
    @Autowired
    private PerfectMeetingMapper perfectMeetingMapper;
    
    @Autowired
    private PerfectPartyMapper perfectPartyMapper;
    
    @Autowired
    private PerfectMeetingPartyMapper perfectMeetingPartyMapper;

    public List<PerfectMeeting> perfectMeetingSelect(String word) {
        LambdaQueryWrapper<PerfectMeeting> wrapper = new LambdaQueryWrapper<>();
        if (!"".equals(word) && null != word) {
            wrapper.like(PerfectMeeting::getCatalogue, word).or().like(PerfectMeeting::getTheme, word).or().like(PerfectMeeting::getAddress, word);
        }

        List<PerfectMeeting> PerfectMeetings = this.perfectMeetingMapper.selectList(wrapper);
        if (PerfectMeetings.isEmpty()) {
            return PerfectMeetings;
        } else {
            for(PerfectMeeting perfectMeeting : PerfectMeetings) {
                Long id = perfectMeeting.getId();
                String personnel = perfectMeeting.getPersonnel();
                if ("0".equals(personnel)) {
                    LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                    List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                    List<PerfectParty> list1 = new ArrayList<>();
                    List<PerfectParty> list2 = new ArrayList<>();
                    if (!perfectParties.isEmpty()) {
                        perfectMeeting.setPartyList(perfectParties);
                    }

                    LambdaQueryWrapper<PerfectMeetingParty> wrapper2 = new LambdaQueryWrapper<>();
                    wrapper2.eq(PerfectMeetingParty::getHostState, 0).eq(PerfectMeetingParty::getPerfectMeetingId, id);

                    for(PerfectMeetingParty perfectMeetingParty : this.perfectMeetingPartyMapper.selectList(wrapper2)) {
                        String perfectMeetingPartyId = perfectMeetingParty.getPerfectPartyId();
                        PerfectParty perfectParty = this.perfectPartyMapper.selectById(perfectMeetingPartyId);
                        list1.add(perfectParty);
                    }

                    perfectMeeting.setHostIdList(list1);
                    LambdaQueryWrapper<PerfectMeetingParty> wrapper3 = new LambdaQueryWrapper<>();
                    wrapper3.eq(PerfectMeetingParty::getRecordState, 0).eq(PerfectMeetingParty::getPerfectMeetingId, id);

                    for(PerfectMeetingParty perfectMeetingParty : this.perfectMeetingPartyMapper.selectList(wrapper3)) {
                        String perfectMeetingPartyId = perfectMeetingParty.getPerfectPartyId();
                        PerfectParty perfectParty = this.perfectPartyMapper.selectById(perfectMeetingPartyId);
                        list2.add(perfectParty);
                    }

                    perfectMeeting.setRecordIdList(list2);
                } else if ("1".equals(personnel)) {
                    List<PerfectParty> list1 = new ArrayList<>();
                    List<PerfectParty> list2 = new ArrayList<>();
                    List<PerfectParty> list3 = new ArrayList<>();
                    LambdaQueryWrapper<PerfectMeetingParty> wrapper1 = new LambdaQueryWrapper<>();
                    wrapper1.eq(PerfectMeetingParty::getPerfectMeetingId, id);
                    List<PerfectMeetingParty> perfectActivityParties = this.perfectMeetingPartyMapper.selectList(wrapper1);
                    if (!perfectActivityParties.isEmpty()) {
                        for(PerfectMeetingParty perfectMeetingParty : perfectActivityParties) {
                            String perfectPartyId = perfectMeetingParty.getPerfectPartyId();
                            PerfectParty perfectParty = this.perfectPartyMapper.selectById(perfectPartyId);
                            list1.add(perfectParty);
                        }
                    }

                    perfectMeeting.setPartyList(list1);
                    LambdaQueryWrapper<PerfectMeetingParty> wrapper2 = new LambdaQueryWrapper<>();
                    wrapper2.eq(PerfectMeetingParty::getHostState, 0).eq(PerfectMeetingParty::getPerfectMeetingId, id);

                    for(PerfectMeetingParty perfectMeetingParty : this.perfectMeetingPartyMapper.selectList(wrapper2)) {
                        String perfectPartyId = perfectMeetingParty.getPerfectPartyId();
                        PerfectParty perfectParty = this.perfectPartyMapper.selectById(perfectPartyId);
                        list2.add(perfectParty);
                    }

                    perfectMeeting.setHostIdList(list2);
                    LambdaQueryWrapper<PerfectMeetingParty> wrapper3 = new LambdaQueryWrapper<>();
                    (wrapper3.eq(PerfectMeetingParty::getRecordState, 0)).eq(PerfectMeetingParty::getPerfectMeetingId, id);

                    for(PerfectMeetingParty perfectMeetingParty : this.perfectMeetingPartyMapper.selectList(wrapper3)) {
                        String perfectPartyId = perfectMeetingParty.getPerfectPartyId();
                        PerfectParty perfectParty = this.perfectPartyMapper.selectById(perfectPartyId);
                        list3.add(perfectParty);
                    }

                    perfectMeeting.setRecordIdList(list3);
                }
            }

            return PerfectMeetings.stream().sorted(Comparator.comparing(PerfectMeeting::getCreateTime).reversed()).collect(Collectors.toList());
        }
    }

    @Transactional
    public String perfectMeetingAdd(PerfectMeeting perfectMeeting) {
        String catalogue = perfectMeeting.getCatalogue();
        String s = Util.stringTest(catalogue);
        if (!"长度符合规范".equals(s)) {
            return "栏目" + s;
        } else {
            String address = perfectMeeting.getAddress();
            String s1 = Util.stringTest(address);
            if (!"长度符合规范".equals(s1)) {
                return "地点" + s1;
            } else {
                String theme = perfectMeeting.getTheme();
                String s2 = Util.stringTest(theme);
                if (!"长度符合规范".equals(s2)) {
                    return "主题" + s2;
                } else {
                    String meetingDate = perfectMeeting.getMeetingDate();
                    String s3 = Util.dateTest(meetingDate);
                    if (!"时间符合规范".equals(s3)) {
                        return "开会时间" + s2;
                    } else {
                        LambdaQueryWrapper<PerfectMeeting> wrapper = new LambdaQueryWrapper<>();
                        wrapper.eq(PerfectMeeting::getCatalogue, catalogue);
                        wrapper.eq(PerfectMeeting::getAddress, address);
                        wrapper.eq(PerfectMeeting::getTheme, theme);
                        wrapper.eq(PerfectMeeting::getMeetingDate, meetingDate);
                        List<PerfectMeeting> perfectMeetings = this.perfectMeetingMapper.selectList(wrapper);
                        if (!perfectMeetings.isEmpty()) {
                            return catalogue + "，" + address + "，" + theme + "，" + meetingDate + "的会议已存在，请重新操作";
                        } else {
                            String requirement = perfectMeeting.getRequirement();
                            if (null != requirement && requirement.length() > 85) {
                                return "要求长度不符合规范";
                            } else {
                                String content = perfectMeeting.getContent();
                                if (content != null && 85 < content.length()) {
                                    return "内容长度不符合规范";
                                } else {
                                    List<PerfectParty> hostIdList = perfectMeeting.getHostIdList();
                                    if (hostIdList.isEmpty()) {
                                        return "主持人不能为空";
                                    } else {
                                        List<PerfectParty> recordIdList = perfectMeeting.getRecordIdList();
                                        if (recordIdList.isEmpty()) {
                                            return "记录人不能为空";
                                        } else {
                                            List<PerfectParty> partyList = perfectMeeting.getPartyList();
                                            if (partyList.isEmpty()) {
                                                perfectMeeting.setPersonnel("0");
                                            } else {
                                                perfectMeeting.setPersonnel("1");
                                            }

                                            this.perfectMeetingMapper.insert(perfectMeeting);
                                            log.info("三会一课会议添加成功 {}", perfectMeeting);
                                            Long perfectMeetingId = perfectMeeting.getId();
                                            if (partyList.isEmpty()) {
                                                LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                                                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                                                if (!perfectParties.isEmpty()) {
                                                    for(PerfectParty perfectParty : perfectParties) {
                                                        PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                        Long id = perfectParty.getId();
                                                        perfectMeetingParty.setHostState(1);
                                                        perfectMeetingParty.setRecordState(1);
                                                        perfectMeetingParty.setPerfectMeetingId(String.valueOf(perfectMeetingId));
                                                        perfectMeetingParty.setPerfectPartyId(String.valueOf(id));

                                                        for(PerfectParty perfectParty1 : hostIdList) {
                                                            Long perfectPartyId = perfectParty1.getId();
                                                            if (perfectPartyId.equals(id)) {
                                                                perfectMeetingParty.setHostState(0);
                                                            }
                                                        }

                                                        for(PerfectParty perfectParty2 : recordIdList) {
                                                            Long perfectPartyId = perfectParty2.getId();
                                                            if (perfectPartyId.equals(id)) {
                                                                perfectMeetingParty.setRecordState(0);
                                                            }
                                                        }

                                                        this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                        log.info("三课一会参会人员记录添加成功 {}", perfectMeetingParty);
                                                    }
                                                }
                                            } else {
                                                for(PerfectParty perfectParty : partyList) {
                                                    PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                    Long perfectPartyId = perfectParty.getId();
                                                    perfectMeetingParty.setHostState(1);
                                                    perfectMeetingParty.setRecordState(1);
                                                    perfectMeetingParty.setPerfectMeetingId(String.valueOf(perfectMeetingId));
                                                    perfectMeetingParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                    log.info("三课一会参会人员记录添加成功 {}", perfectMeetingParty);
                                                }

                                                for(PerfectParty perfectParty1 : hostIdList) {
                                                    Long id = perfectParty1.getId();
                                                    PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                    perfectMeetingParty.setHostState(0);
                                                    perfectMeetingParty.setRecordState(1);
                                                    perfectMeetingParty.setPerfectMeetingId(String.valueOf(perfectMeetingId));
                                                    perfectMeetingParty.setPerfectPartyId(String.valueOf(id));
                                                    LambdaQueryWrapper<PerfectMeetingParty> wrapper1 = new LambdaQueryWrapper<>();
                                                    wrapper1.eq(PerfectMeetingParty::getPerfectPartyId, id).eq(PerfectMeetingParty::getPerfectMeetingId, perfectMeetingId);
                                                    List<PerfectMeetingParty> perfectMeetingPartys = this.perfectMeetingPartyMapper.selectList(wrapper1);
                                                    if (perfectMeetingPartys.isEmpty()) {
                                                        this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                    } else {
                                                        for(PerfectMeetingParty perfectMeetingParty1 : perfectMeetingPartys) {
                                                            perfectMeetingParty1.setHostState(0);
                                                            this.perfectMeetingPartyMapper.updateById(perfectMeetingParty1);
                                                        }
                                                    }
                                                }

                                                for(PerfectParty perfectParty2 : recordIdList) {
                                                    Long id = perfectParty2.getId();
                                                    PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                    perfectMeetingParty.setHostState(1);
                                                    perfectMeetingParty.setRecordState(0);
                                                    perfectMeetingParty.setPerfectMeetingId(String.valueOf(perfectMeetingId));
                                                    perfectMeetingParty.setPerfectPartyId(String.valueOf(id));
                                                    LambdaQueryWrapper<PerfectMeetingParty> wrapper1 = new LambdaQueryWrapper<>();
                                                    wrapper1.eq(PerfectMeetingParty::getPerfectPartyId, id).eq(PerfectMeetingParty::getPerfectMeetingId, perfectMeetingId);
                                                    List<PerfectMeetingParty> perfectMeetingPartys = this.perfectMeetingPartyMapper.selectList(wrapper1);
                                                    if (perfectMeetingPartys.isEmpty()) {
                                                        this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                    } else {
                                                        for(PerfectMeetingParty perfectMeetingParty1 : perfectMeetingPartys) {
                                                            perfectMeetingParty1.setRecordState(0);
                                                            this.perfectMeetingPartyMapper.updateById(perfectMeetingParty1);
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

    public PerfectMeeting perfectMeetingGetInfo(List<String> idList) {
        List<String> list = new ArrayList<>();
        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        PerfectMeeting perfectMeeting = new PerfectMeeting();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                perfectMeeting = this.perfectMeetingMapper.selectById(id);
                LambdaQueryWrapper<PerfectMeetingParty> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(PerfectMeetingParty::getPerfectMeetingId, id);

                for(PerfectMeetingParty perfectMeetingParty : this.perfectMeetingPartyMapper.selectList(wrapper)) {
                    String perfectPartyId = perfectMeetingParty.getPerfectPartyId();
                    list.add(perfectPartyId);
                    int hostState = perfectMeetingParty.getHostState();
                    if (hostState == 0) {
                        list1.add(perfectPartyId);
                    }

                    int recordState = perfectMeetingParty.getRecordState();
                    if (recordState == 0) {
                        list2.add(perfectPartyId);
                    }
                }

                LambdaQueryWrapper<PerfectParty> wrapper1 = new LambdaQueryWrapper<>();
                wrapper1.in(PerfectParty::getId, list);
                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper1);
                perfectMeeting.setPartyList(perfectParties);
                LambdaQueryWrapper<PerfectParty> wrapper2 = new LambdaQueryWrapper<>();
                wrapper2.in(PerfectParty::getId, list1);
                List<PerfectParty> perfectParties1 = this.perfectPartyMapper.selectList(wrapper2);
                perfectMeeting.setHostIdList(perfectParties1);
                LambdaQueryWrapper<PerfectParty> wrapper3 = new LambdaQueryWrapper<>();
                wrapper3.in(PerfectParty::getId, list2);
                List<PerfectParty> perfectParties2 = this.perfectPartyMapper.selectList(wrapper3);
                perfectMeeting.setRecordIdList(perfectParties2);
                List<FileUploadVo> fileUploadVos = SetFilePathCommon.setPathVo(perfectMeeting.getFile());
                perfectMeeting.setFilePath(fileUploadVos);
            }
        }

        return perfectMeeting;
    }

    @Transactional
    public String perfectMeetingUpdate(PerfectMeeting perfectMeeting) {
        Long id = perfectMeeting.getId();
        String catalogue = perfectMeeting.getCatalogue();
        String s = Util.stringTest(catalogue);
        if (!"长度符合规范".equals(s)) {
            return "栏目" + s;
        } else {
            String address = perfectMeeting.getAddress();
            String s1 = Util.stringTest(address);
            if (!"长度符合规范".equals(s1)) {
                return "地点" + s1;
            } else {
                String theme = perfectMeeting.getTheme();
                String s2 = Util.stringTest(theme);
                if (!"长度符合规范".equals(s2)) {
                    return "主题" + s2;
                } else {
                    String meetingDate = perfectMeeting.getMeetingDate();
                    String s3 = Util.dateTest(meetingDate);
                    if (!"时间符合规范".equals(s3)) {
                        return "开会时间" + s2;
                    } else {
                        LambdaQueryWrapper<PerfectMeeting> wrapper = new LambdaQueryWrapper<>();
                        wrapper.eq(PerfectMeeting::getCatalogue, catalogue);
                        wrapper.eq(PerfectMeeting::getAddress, address);
                        wrapper.eq(PerfectMeeting::getTheme, theme);
                        wrapper.eq(PerfectMeeting::getMeetingDate, meetingDate);
                        wrapper.ne(PerfectMeeting::getId, id);
                        List<PerfectMeeting> perfectMeetings = this.perfectMeetingMapper.selectList(wrapper);
                        if (!perfectMeetings.isEmpty()) {
                            return catalogue + "，" + address + "，" + theme + "，" + meetingDate + "的会议已存在，请重新操作";
                        } else {
                            String requirement = perfectMeeting.getRequirement();
                            if (null != requirement && requirement.length() > 100) {
                                return "要求长度不符合规范";
                            } else {
                                String content = perfectMeeting.getContent();
                                if (content != null && 20000 < content.length()) {
                                    return "内容长度不符合规范";
                                } else {
                                    List<PerfectParty> hostIdList = perfectMeeting.getHostIdList();
                                    if (hostIdList.isEmpty()) {
                                        return "主持人不能为空";
                                    } else {
                                        List<PerfectParty> recordIdList = perfectMeeting.getRecordIdList();
                                        if (recordIdList.isEmpty()) {
                                            return "记录人不能为空";
                                        } else {
                                            List<PerfectParty> partyList = perfectMeeting.getPartyList();
                                            if (partyList.isEmpty()) {
                                                perfectMeeting.setPersonnel("0");
                                            } else {
                                                perfectMeeting.setPersonnel("1");
                                            }

                                            this.perfectMeetingMapper.updateById(perfectMeeting);
                                            log.info("三会一课会议添加成功 {}", perfectMeeting);
                                            LambdaQueryWrapper<PerfectMeetingParty> wrapper1 = new LambdaQueryWrapper<>();
                                            wrapper1.eq(PerfectMeetingParty::getPerfectMeetingId, id);
                                            this.perfectMeetingPartyMapper.delete(wrapper1);
                                            if (partyList.isEmpty()) {
                                                LambdaQueryWrapper<PerfectParty> wrapper2 = new LambdaQueryWrapper<>();
                                                List<PerfectParty> perfectParties = this.perfectPartyMapper.selectList(wrapper2);
                                                if (!perfectParties.isEmpty()) {
                                                    for(PerfectParty perfectParty : perfectParties) {
                                                        PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                        Long perfectPartyId = perfectParty.getId();
                                                        perfectMeetingParty.setHostState(1);
                                                        perfectMeetingParty.setRecordState(1);

                                                        for(PerfectParty perfectParty1 : hostIdList) {
                                                            Long id1 = perfectParty1.getId();
                                                            if (perfectPartyId.equals(id1)) {
                                                                perfectMeetingParty.setHostState(0);
                                                            }
                                                        }

                                                        for(PerfectParty perfectParty2 : recordIdList) {
                                                            Long id1 = perfectParty2.getId();
                                                            if (perfectPartyId.equals(id1)) {
                                                                perfectMeetingParty.setRecordState(0);
                                                            }
                                                        }

                                                        perfectMeetingParty.setPerfectMeetingId(String.valueOf(id));
                                                        perfectMeetingParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                        this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                        log.info("三会一课参会人员记录添加成功 {}", perfectMeetingParty);
                                                    }
                                                }
                                            } else {
                                                for(PerfectParty perfectParty : partyList) {
                                                    PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                    Long perfectPartyId = perfectParty.getId();
                                                    perfectMeetingParty.setHostState(1);
                                                    perfectMeetingParty.setRecordState(1);
                                                    perfectMeetingParty.setPerfectMeetingId(String.valueOf(id));
                                                    perfectMeetingParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                    log.info("三会一课参会人员记录添加成功 {}", perfectMeetingParty);
                                                }

                                                for(PerfectParty perfectParty1 : hostIdList) {
                                                    Long perfectPartyId = perfectParty1.getId();
                                                    PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                    perfectMeetingParty.setHostState(0);
                                                    perfectMeetingParty.setRecordState(1);
                                                    perfectMeetingParty.setPerfectMeetingId(String.valueOf(id));
                                                    perfectMeetingParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    LambdaQueryWrapper<PerfectMeetingParty> wrapper2 = new LambdaQueryWrapper<>();
                                                    (wrapper2.eq(PerfectMeetingParty::getPerfectPartyId, perfectPartyId)).eq(PerfectMeetingParty::getPerfectMeetingId, id);
                                                    List<PerfectMeetingParty> perfectMeetingPartys = this.perfectMeetingPartyMapper.selectList(wrapper2);
                                                    if (perfectMeetingPartys.isEmpty()) {
                                                        this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                    } else {
                                                        for(PerfectMeetingParty perfectMeetingParty1 : perfectMeetingPartys) {
                                                            perfectMeetingParty1.setHostState(0);
                                                            this.perfectMeetingPartyMapper.updateById(perfectMeetingParty1);
                                                        }
                                                    }
                                                }

                                                for(PerfectParty perfectParty2 : recordIdList) {
                                                    Long perfectPartyId = perfectParty2.getId();
                                                    PerfectMeetingParty perfectMeetingParty = new PerfectMeetingParty();
                                                    perfectMeetingParty.setHostState(1);
                                                    perfectMeetingParty.setRecordState(0);
                                                    perfectMeetingParty.setPerfectMeetingId(String.valueOf(id));
                                                    perfectMeetingParty.setPerfectPartyId(String.valueOf(perfectPartyId));
                                                    LambdaQueryWrapper<PerfectMeetingParty> wrapper2 = new LambdaQueryWrapper<>();
                                                    wrapper2.eq(PerfectMeetingParty::getPerfectPartyId, perfectPartyId).eq(PerfectMeetingParty::getPerfectMeetingId, id);
                                                    List<PerfectMeetingParty> perfectPartyDayPartys = this.perfectMeetingPartyMapper.selectList(wrapper2);
                                                    if (perfectPartyDayPartys.isEmpty()) {
                                                        this.perfectMeetingPartyMapper.insert(perfectMeetingParty);
                                                    } else {
                                                        for(PerfectMeetingParty perfectMeetingParty1 : perfectPartyDayPartys) {
                                                            perfectMeetingParty1.setRecordState(0);
                                                            this.perfectMeetingPartyMapper.updateById(perfectMeetingParty1);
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
                PerfectMeeting perfectMeeting = this.perfectMeetingMapper.selectById(id);
                if (null == perfectMeeting) {
                    return "未发现该会议的信息";
                }

                LambdaQueryWrapper<PerfectMeetingParty> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(PerfectMeetingParty::getPerfectMeetingId, id);
                this.perfectMeetingPartyMapper.delete(wrapper);
                this.perfectMeetingMapper.deleteById(id);
                log.info("会议删除成功！ {}", id);
            }

            return "删除成功";
        } else {
            return "提交的参数异常";
        }
    }
}

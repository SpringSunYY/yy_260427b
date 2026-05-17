package com.ruoyi.web.pojo.DTO;

import com.ruoyi.web.pojo.PerfectBacklog;
import lombok.Data;

import java.util.List;

/* loaded from: DtoIndex.class */
@Data
public class DtoIndex {
    private PerfectPartyVoo partyCount;
    private PerfectPeopleManagementVoo populationCount;
    private PerfectBusinessManagementVoo businessManagementCount;
    private PerfectBusinessManagementVoo employmentCount;
    private ThreeWorkOpenCountVo threeWorkOpenCount;
    private LandscapingVo landscapingVo;
    private List<PerfectBacklog> perfectBacklogs;
    private Integer perfectBacklogsCount;
    private PerfectBuildingManagementVo perfectBuildingManagementVo;
    private PerfectMeetingVo meetingCount;
    private PerfectPropertyManagementVo perfectPropertyManagementVo;
    private RuralGovernmentVo ruralGovernmentVo;
    private Integer perfectConvenienceCount;
    private String drawing;

}

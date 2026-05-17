//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.http.HttpUtils;
import com.ruoyi.web.pojo.DTO.DtoIndex;
import com.ruoyi.web.pojo.DTO.LandscapingVo;
import com.ruoyi.web.pojo.DTO.PerfectBuildingManagementVo;
import com.ruoyi.web.pojo.DTO.PerfectBusinessManagementVoo;
import com.ruoyi.web.pojo.DTO.PerfectMeetingVo;
import com.ruoyi.web.pojo.DTO.PerfectPartyVoo;
import com.ruoyi.web.pojo.DTO.PerfectPeopleManagementVoo;
import com.ruoyi.web.pojo.DTO.PerfectPropertyManagementVo;
import com.ruoyi.web.pojo.DTO.RuralGovernmentVo;
import com.ruoyi.web.pojo.DTO.ThreeWorkOpenCountVo;
import com.ruoyi.web.pojo.DTO.WeiXingUserVo;
import com.ruoyi.web.service.SmartPartyBuildingService;
import com.ruoyi.web.util.AESUtils;
import com.ruoyi.web.util.PerfectPartyUtil;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SmartPartyBuildingServiceImpl implements SmartPartyBuildingService {
    private static final Logger log = LoggerFactory.getLogger(SmartPartyBuildingServiceImpl.class);
    @Autowired
    private PerfectPartyUtil perfectPartyUtil;
    @Autowired
    private AESUtils aESUtils;

    public DtoIndex selectErpDtoIndex() throws ParseException {
        DtoIndex dtoIndex = new DtoIndex();
        PerfectPartyVoo stringIntegerMap = this.perfectPartyUtil.partyCountList("category");
        PerfectPeopleManagementVoo sex = this.perfectPartyUtil.populationCountList("sex");
        PerfectBusinessManagementVoo industryInvolved = this.perfectPartyUtil.businessManagementCountList("industryInvolved");
        PerfectBusinessManagementVoo employment = this.perfectPartyUtil.businessManagementCountList("employment");
        LandscapingVo landscapingVo = this.perfectPartyUtil.landscapingList("year");
        Integer integer1 = this.perfectPartyUtil.perfectBacklogList();
        ThreeWorkOpenCountVo threeWorkOpenCountVo = this.perfectPartyUtil.threeWorkOpenList("type");
        PerfectMeetingVo perfectMeetingVo = this.perfectPartyUtil.meetingList();
        PerfectPropertyManagementVo perfectPropertyManagementVo = this.perfectPartyUtil.propertyManagementList();
        RuralGovernmentVo ruralGovernmentVo = this.perfectPartyUtil.ruralGovernmentList();
        Integer integer = this.perfectPartyUtil.perfectConvenienceList();
        String drawing = this.perfectPartyUtil.drawing();
        PerfectBuildingManagementVo perfectBuildingManagementVo = this.perfectPartyUtil.buildingManagementList();
        dtoIndex.setPartyCount(stringIntegerMap);
        dtoIndex.setPopulationCount(sex);
        dtoIndex.setBusinessManagementCount(industryInvolved);
        dtoIndex.setEmploymentCount(employment);
        dtoIndex.setLandscapingVo(landscapingVo);
        dtoIndex.setPerfectBacklogsCount(integer1);
        dtoIndex.setThreeWorkOpenCount(threeWorkOpenCountVo);
        dtoIndex.setMeetingCount(perfectMeetingVo);
        dtoIndex.setPerfectPropertyManagementVo(perfectPropertyManagementVo);
        dtoIndex.setRuralGovernmentVo(ruralGovernmentVo);
        dtoIndex.setPerfectConvenienceCount(integer);
        dtoIndex.setDrawing(drawing);
        dtoIndex.setPerfectBuildingManagementVo(perfectBuildingManagementVo);
        return dtoIndex;
    }

    public Map<String, String> selectPhone(String code) {
        String appid = "wx4749d77cd89ba7e0";
        String secret = "2baacbbb471c40aebbfba305fc0c2b32";
        String loginUrl = "https://api.weixin.qq.com/sns/jscode2session?appid=" + appid + "&secret=" + secret + "&js_code=" + code + "&grant_type=authorization_code";
        String result = HttpUtils.sendGet(loginUrl);
        JSONObject jsonObject = JSON.parseObject(result);
        String openId = jsonObject.get("openid").toString();
        String sessionKey = jsonObject.get("session_key").toString();
        Map<String, String> map = new HashMap<>();
        map.put("openid", openId);
        map.put("session_key", sessionKey);
        return map;
    }

    public JSONObject selectUser(WeiXingUserVo weiXingUserVo) {
        String openid = weiXingUserVo.getOpenid();
        String sessionKey = weiXingUserVo.getSessionKey();
        String encryptedData = weiXingUserVo.getEncryptedData();
        String iv = weiXingUserVo.getIv();
        String decrypt = this.aESUtils.decrypt(encryptedData, sessionKey, iv);
        JSONObject jsonObject = JSON.parseObject(decrypt);
        String nickName = jsonObject.getString("nickName");
        String gender = jsonObject.getString("gender");
        String avatarUrl = jsonObject.getString("avatarUrl");
        return jsonObject;
    }
}

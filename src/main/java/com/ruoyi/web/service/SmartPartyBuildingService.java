package com.ruoyi.web.service;

import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.web.pojo.DTO.DtoIndex;
import com.ruoyi.web.pojo.DTO.WeiXingUserVo;
import java.text.ParseException;
import java.util.Map;

/* loaded from: SmartPartyBuildingService.class */
public interface SmartPartyBuildingService {
    DtoIndex selectErpDtoIndex() throws ParseException;

    Map<String, String> selectPhone(String str);

    JSONObject selectUser(WeiXingUserVo weiXingUserVo);
}

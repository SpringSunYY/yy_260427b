package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectParty;
import java.util.List;

/* loaded from: IPerfectPartyService.class */
public interface IPerfectPartyService extends IService<PerfectParty> {
    List<PerfectParty> perfectPartySelect(String str, String str2, String str3, String str4);

    String perfectPartyAdd(PerfectParty perfectParty);

    List<PerfectParty> perfectPartyGetInfo(List<String> list);

    String perfectPartyUpdate(PerfectParty perfectParty);

    String perfectPartyRemove(List<String> list);
}

package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectCompanyParty;
import java.util.List;

/* loaded from: IPerfectCompanyPartyService.class */
public interface IPerfectCompanyPartyService extends IService<PerfectCompanyParty> {
    List<PerfectCompanyParty> perfectDictSelect();

    String perfectDictAdd(PerfectCompanyParty perfectCompanyParty);

    List<PerfectCompanyParty> perfectDictGetInfo(List<String> list);

    String perfectDictUpdate(PerfectCompanyParty perfectCompanyParty);

    String perfectDictRemove(List<String> list);
}

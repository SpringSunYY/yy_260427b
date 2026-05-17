package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectDict;
import java.util.List;

/* loaded from: IPerfectDictService.class */
public interface IPerfectDictService extends IService<PerfectDict> {
    List<PerfectDict> perfectDictSelect(String str);

    String perfectDictAdd(PerfectDict perfectDict);

    List<PerfectDict> perfectDictGetInfo(List<String> list);

    String perfectDictUpdate(PerfectDict perfectDict);

    String perfectDictRemove(List<String> list);
}

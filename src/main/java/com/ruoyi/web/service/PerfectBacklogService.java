package com.ruoyi.web.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.web.pojo.PerfectBacklog;
import java.util.List;

/* loaded from: PerfectBacklogService.class */
public interface PerfectBacklogService extends IService<PerfectBacklog> {
    List<PerfectBacklog> listByKeyWord(String str);
}

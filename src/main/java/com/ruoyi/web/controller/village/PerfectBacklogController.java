package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.pojo.PerfectBacklog;
import com.ruoyi.web.service.PerfectBacklogService;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/village/backlog"})
@RestController
@Validated
/* loaded from: PerfectBacklogController.class */
public class PerfectBacklogController extends BaseController {
    @Autowired
    private PerfectBacklogService managementService;
    @Autowired
    private ISysUserService userService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectBacklog perfectBacklog) {
        perfectBacklog.setReportPerson(getUserId().toString());
        return ReturnResult.result(this.managementService.save(perfectBacklog));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectBacklog perfectBacklog) {
        if (!check(perfectBacklog)) {
            return R.failed("事项标题 上报人 上报时间 上报事项 等项不允许修改");
        }
        perfectBacklog.setReporter(getUserId());
        return ReturnResult.result(this.managementService.updateById(perfectBacklog));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        return R.ok(setName((PerfectBacklog) this.managementService.getById(id)));
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord) {
        List<PerfectBacklog> list;
        new ArrayList<>();
        List<PerfectBacklog> result = new ArrayList<>();
        if (null == keyWord || "".equals(keyWord)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(keyWord);
        }
        for (PerfectBacklog perfectBacklog : list) {
            result.add(setName(perfectBacklog));
        }
        return new TableDataInfo((List) result.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), result.size(), 200);
    }

    private boolean check(PerfectBacklog perfectBacklog) {
        PerfectBacklog one = (PerfectBacklog) this.managementService.getById(perfectBacklog.getId());
        if (!one.getTitle().equals(perfectBacklog.getTitle()) || !one.getReportPerson().equals(perfectBacklog.getReportPerson()) || !one.getReportTime().equals(perfectBacklog.getReportTime()) || !one.getReportMatter().equals(perfectBacklog.getReportMatter())) {
            return false;
        }
        return true;
    }

    private PerfectBacklog setName(PerfectBacklog perfectBacklog) {
        if (null != perfectBacklog.getReportPerson() && !"".equals(perfectBacklog.getReportPerson())) {
            perfectBacklog.setReportPersonName(this.userService.selectUserById(Long.valueOf(perfectBacklog.getReportPerson())).getUserName());
        }
        if (null != perfectBacklog.getReporter() && !"".equals(perfectBacklog.getReporter())) {
            perfectBacklog.setReporterName(this.userService.selectUserById(Long.valueOf(perfectBacklog.getReporter().longValue())).getUserName());
        }
        return perfectBacklog;
    }
}

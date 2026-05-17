package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.pojo.PerfectConfigRefresh;
import com.ruoyi.web.service.PerfectConfigRefreshService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/village/configRefresh"})
@RestController
/* loaded from: PerfectConfigRefreshController.class */
public class PerfectConfigRefreshController extends BaseController {
    @Autowired
    private PerfectConfigRefreshService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectConfigRefresh perfectConfigRefresh) {
        return ReturnResult.result(this.managementService.save(perfectConfigRefresh));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectConfigRefresh perfectConfigRefresh) {
        return ReturnResult.result(this.managementService.updateById(perfectConfigRefresh));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        return R.ok((PerfectConfigRefresh) this.managementService.getById(id));
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
        List<PerfectConfigRefresh> list = this.managementService.list();
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.web.pojo.PerfectOperate;
import com.ruoyi.web.service.IPerfectOperateService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/operate"})
@RestController
/* loaded from: PerfectOperateController.class */
public class PerfectOperateController extends BaseController {
    @Autowired
    private IPerfectOperateService iPerfectOperateService;

    @GetMapping({"/list"})
    public R partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String type) {
        return R.ok(this.iPerfectOperateService.perfectMeetingSelect(type));
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody List<PerfectOperate> perfectOperateList) {
        List<PerfectOperate> perfectOperates = this.iPerfectOperateService.perfectMeetingAdd(perfectOperateList);
        if (perfectOperates.isEmpty()) {
            R.fail("新增失败");
        }
        return R.ok(perfectOperates);
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody List<PerfectOperate> perfectOperateList) {
        List<PerfectOperate> perfectOperates = this.iPerfectOperateService.perfectMeetingUpdate(perfectOperateList);
        if (perfectOperates.isEmpty()) {
            R.fail("更新失败");
        }
        return R.ok(perfectOperates);
    }
}

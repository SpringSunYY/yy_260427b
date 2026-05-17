package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.service.IPerfectPartyService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/party"})
@RestController
/* loaded from: PerfectPartyController.class */
public class PerfectPartyController extends BaseController {
    @Autowired
    private IPerfectPartyService perfectPartyService;

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String word, @RequestParam(required = false) String startTime, @RequestParam(required = false) String endTime, @RequestParam(required = false) String userType) {
        List<PerfectParty> list = this.perfectPartyService.perfectPartySelect(word, startTime, endTime, userType);
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R partyAdd(@RequestBody PerfectParty perfectParty) {
        String s = this.perfectPartyService.perfectPartyAdd(perfectParty);
        if (!"新增成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/getInfo"})
    public R partyGetInfo(@RequestParam("ids") List<String> ids) {
        List<PerfectParty> list = this.perfectPartyService.perfectPartyGetInfo(ids);
        if (!list.isEmpty()) {
            return R.ok(list);
        }
        return R.ok("未查询到该党员信息！");
    }

    @PostMapping({"/update"})
    public R partyUpdate(@RequestBody PerfectParty perfectParty) {
        String s = this.perfectPartyService.perfectPartyUpdate(perfectParty);
        if (!"修改成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        String s = this.perfectPartyService.perfectPartyRemove(ids);
        if (!"删除成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }
}

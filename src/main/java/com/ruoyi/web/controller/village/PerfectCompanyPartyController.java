package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.pojo.PerfectCompanyParty;
import com.ruoyi.web.service.IPerfectCompanyPartyService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/company"})
@RestController
/* loaded from: PerfectCompanyPartyController.class */
public class PerfectCompanyPartyController extends BaseController {
    @Autowired
    private IPerfectCompanyPartyService perfectCompanyPartyService;

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
        List<PerfectCompanyParty> list = this.perfectCompanyPartyService.perfectDictSelect();
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody PerfectCompanyParty perfectCompanyParty) {
        String s = this.perfectCompanyPartyService.perfectDictAdd(perfectCompanyParty);
        if (!"新增成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/getInfo"})
    public R dictGetInfo(@RequestParam("ids") List<String> ids) {
        List<PerfectCompanyParty> list = this.perfectCompanyPartyService.perfectDictGetInfo(ids);
        if (!list.isEmpty()) {
            return R.ok(list);
        }
        return R.fail("未查询到该单位信息！");
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody PerfectCompanyParty perfectCompanyParty) {
        String s = this.perfectCompanyPartyService.perfectDictUpdate(perfectCompanyParty);
        if (!"修改成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        String s = this.perfectCompanyPartyService.perfectDictRemove(ids);
        if (!"删除成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }
}

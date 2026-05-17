package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.pojo.PerfectUser;
import com.ruoyi.web.service.IPerfectUserService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/perfect/user"})
@RestController
/* loaded from: PerfectUserController.class */
public class PerfectUserController extends BaseController {
    @Autowired
    private IPerfectUserService iPerfectUserService;

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(defaultValue = "00") String userType) {
        List<PerfectUser> list = this.iPerfectUserService.perfectMeetingSelect(userType);
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody PerfectUser perfectUser) {
        String s = this.iPerfectUserService.perfectMeetingAdd(perfectUser);
        if (!"新增成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/getInfo"})
    public R dictGetInfo(@RequestParam("ids") List<String> ids) {
        List<PerfectUser> list = this.iPerfectUserService.perfectMeetingGetInfo(ids);
        if (null != list) {
            return R.ok(list);
        }
        return R.ok("未查询到该主题党日信息！");
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody PerfectUser perfectUser) {
        String s = this.iPerfectUserService.perfectMeetingUpdate(perfectUser);
        if (!"修改成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        String s = this.iPerfectUserService.perfectMeetingRemove(ids);
        if (!"删除成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }
}

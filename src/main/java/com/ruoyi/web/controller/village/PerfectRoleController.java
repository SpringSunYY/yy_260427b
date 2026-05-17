package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.pojo.PerfectRole;
import com.ruoyi.web.service.IPerfectRoleService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/perfect/role"})
@RestController
/* loaded from: PerfectRoleController.class */
public class PerfectRoleController extends BaseController {
    @Autowired
    private IPerfectRoleService iPerfectRoleService;

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize) {
        List<PerfectRole> list = this.iPerfectRoleService.perfectMeetingSelect();
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody PerfectRole perfectRole) {
        String s = this.iPerfectRoleService.perfectMeetingAdd(perfectRole);
        if (!"新增成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/getInfo"})
    public R dictGetInfo(@RequestParam("ids") List<String> ids) {
        List<PerfectRole> list = this.iPerfectRoleService.perfectMeetingGetInfo(ids);
        if (null != list) {
            return R.ok(list);
        }
        return R.ok("未查询到该主题党日信息！");
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody PerfectRole perfectRole) {
        String s = this.iPerfectRoleService.perfectMeetingUpdate(perfectRole);
        if (!"修改成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        String s = this.iPerfectRoleService.perfectMeetingRemove(ids);
        if (!"删除成功".equals(s)) {
            return R.fail(s);
        }
        return R.ok(s);
    }
}

package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.pojo.PerfectDict;
import com.ruoyi.web.service.IPerfectDictService;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/dict"})
@RestController
/* loaded from: PerfectDictController.class */
public class PerfectDictController extends BaseController {
    @Autowired
    private IPerfectDictService iPerfectDictService;

    @GetMapping({"/list"})
    public TableDataInfo partySelect(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String dictState) {
        List<PerfectDict> list = this.iPerfectDictService.perfectDictSelect(dictState);
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }

    @PostMapping({"/add"})
    public R dictAdd(@RequestBody PerfectDict perfectDict) {
        return R.ok(this.iPerfectDictService.perfectDictAdd(perfectDict));
    }

    @PostMapping({"/getInfo"})
    public R dictGetInfo(@RequestParam("ids") List<String> ids) {
        List<PerfectDict> list = this.iPerfectDictService.perfectDictGetInfo(ids);
        if (!list.isEmpty()) {
            return R.ok(list);
        }
        return R.ok("未查询到该字典项信息！");
    }

    @PostMapping({"/update"})
    public R dictUpdate(@RequestBody PerfectDict perfectDict) {
        return R.ok(this.iPerfectDictService.perfectDictUpdate(perfectDict));
    }

    @PostMapping({"/remove"})
    public R partyRemove(@RequestParam("ids") List<String> ids) {
        return R.ok(this.iPerfectDictService.perfectDictRemove(ids));
    }
}

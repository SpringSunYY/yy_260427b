package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.pojo.PerfectLandscaping;
import com.ruoyi.web.service.PerfectLandscapingService;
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

@RequestMapping({"/village/landscaping"})
@Validated
@RestController
/* loaded from: PerfectLandscapingController.class */
public class PerfectLandscapingController {
    @Autowired
    private PerfectLandscapingService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectLandscaping perfectLandscaping) {
        return ReturnResult.result(this.managementService.save(perfectLandscaping));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectLandscaping perfectLandscaping) {
        return ReturnResult.result(this.managementService.updateById(perfectLandscaping));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        return R.ok((PerfectLandscaping) this.managementService.getById(id));
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord) {
        List<PerfectLandscaping> list;
        new ArrayList<>();
        if (null == keyWord || "".equals(keyWord)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(keyWord);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

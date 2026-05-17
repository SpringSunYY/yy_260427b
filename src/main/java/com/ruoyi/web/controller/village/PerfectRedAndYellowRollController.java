package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectRedAndYellowRoll;
import com.ruoyi.web.service.PerfectRedAndYellowRollService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/village/redAndYellow"})
@RestController
@Validated
/* loaded from: PerfectRedAndYellowRollController.class */
public class PerfectRedAndYellowRollController {
    @Autowired
    private PerfectRedAndYellowRollService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectRedAndYellowRoll perfectRedAndYellowRoll) {
        perfectRedAndYellowRoll.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectRedAndYellowRoll));
        return ReturnResult.result(this.managementService.save(perfectRedAndYellowRoll));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectRedAndYellowRoll perfectRedAndYellowRoll) {
        perfectRedAndYellowRoll.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectRedAndYellowRoll));
        return ReturnResult.result(this.managementService.updateById(perfectRedAndYellowRoll));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectRedAndYellowRoll byId = (PerfectRedAndYellowRoll) this.managementService.getById(id);
        byId.setFilePath(SetFilePathCommon.setPathVo(byId.getFile()));
        return R.ok(byId);
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord, @RequestParam(required = false) String type) {
        Page page;
        Page page2 = new Page((long) pageNum, (long) pageSize);
        page2.setDesc(new String[]{"create_time"});
        if (null == type || "".equals(type)) {
            if (null == keyWord || "".equals(keyWord)) {
                page = (Page) this.managementService.page(page2, null);
            } else {
                page = this.managementService.listByKeyWord(keyWord, page2);
            }
            return new TableDataInfo(page.getRecords(), Integer.valueOf(Long.valueOf(page.getTotal()).toString()).intValue(), 200);
        }
        Page page3 = this.managementService.listByType(type, page2);
        return new TableDataInfo(page3.getRecords(), Integer.valueOf(Long.valueOf(page3.getTotal()).toString()).intValue(), 200);
    }
}

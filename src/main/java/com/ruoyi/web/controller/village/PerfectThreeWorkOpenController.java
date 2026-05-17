package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectThreeWorkOpen;
import com.ruoyi.web.service.PerfectThreeWorkOpenService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/village/workOpen"})
@RestController
@Validated
/* loaded from: PerfectThreeWorkOpenController.class */
public class PerfectThreeWorkOpenController {
    @Autowired
    private PerfectThreeWorkOpenService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectThreeWorkOpen perfectThreeWorkOpen) {
        perfectThreeWorkOpen.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectThreeWorkOpen));
        return ReturnResult.result(this.managementService.save(perfectThreeWorkOpen));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectThreeWorkOpen perfectThreeWorkOpen) {
        perfectThreeWorkOpen.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectThreeWorkOpen));
        return ReturnResult.result(this.managementService.updateById(perfectThreeWorkOpen));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectThreeWorkOpen byId = (PerfectThreeWorkOpen) this.managementService.getById(id);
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

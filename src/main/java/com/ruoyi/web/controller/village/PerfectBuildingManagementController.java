package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectBuildingManagement;
import com.ruoyi.web.service.IPerfectBuildingManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping({"/village/building"})
@RestController
@Validated
/* loaded from: PerfectBuildingManagementController.class */
public class PerfectBuildingManagementController extends BaseController {
    @Autowired
    private IPerfectBuildingManagementService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectBuildingManagement perfectBuildingManagement) {
        perfectBuildingManagement.setPhoto(SetFilePathCommon.fileSaveOrUpdate(perfectBuildingManagement));
        return ReturnResult.result(this.managementService.save(perfectBuildingManagement));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectBuildingManagement perfectBuildingManagement) {
        perfectBuildingManagement.setPhoto(SetFilePathCommon.fileSaveOrUpdate(perfectBuildingManagement));
        return ReturnResult.result(this.managementService.updateById(perfectBuildingManagement));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectBuildingManagement byId = (PerfectBuildingManagement) this.managementService.getById(id);
        byId.setFilePath(SetFilePathCommon.setPathVo(byId.getPhoto()));
        return R.ok(byId);
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord) {
        List<PerfectBuildingManagement> list;
        new ArrayList<>();
        if (null == keyWord || "".equals(keyWord)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(keyWord);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

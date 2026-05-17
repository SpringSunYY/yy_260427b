package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectResearchProcess;
import com.ruoyi.web.service.PerfectResearchProcessService;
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

@RequestMapping({"/village/research"})
@RestController
@Validated
/* loaded from: PerfectResearchProcessController.class */
public class PerfectResearchProcessController extends BaseController {
    @Autowired
    private PerfectResearchProcessService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectResearchProcess perfectResearchProcess) {
        perfectResearchProcess.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectResearchProcess));
        return ReturnResult.result(this.managementService.save(perfectResearchProcess));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectResearchProcess perfectResearchProcess) {
        perfectResearchProcess.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectResearchProcess));
        return ReturnResult.result(this.managementService.updateById(perfectResearchProcess));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectResearchProcess byId = (PerfectResearchProcess) this.managementService.getById(id);
        byId.setFilePath(SetFilePathCommon.setPathVo(byId.getFile()));
        return R.ok(byId);
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord) {
        List<PerfectResearchProcess> list;
        new ArrayList<>();
        if (null == keyWord || "".equals(keyWord)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(keyWord);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectConvenience;
import com.ruoyi.web.service.IPerfectConvenienceService;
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

@RequestMapping({"/village/serve"})
@Validated
@RestController
/* loaded from: PerfectConvenienceController.class */
public class PerfectConvenienceController extends BaseController {
    @Autowired(required = true)
    private IPerfectConvenienceService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectConvenience perfectConvenience) {
        perfectConvenience.setMaterialTemplateurl(SetFilePathCommon.fileSaveOrUpdate(perfectConvenience));
        if (perfectConvenience.getMaterialTemplateurl() == null) {
            perfectConvenience.setMaterialTemplate("无");
        } else {
            perfectConvenience.setMaterialTemplate("有");
        }
        return ReturnResult.result(this.managementService.save(perfectConvenience));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectConvenience perfectConvenience) {
        perfectConvenience.setMaterialTemplateurl(SetFilePathCommon.fileSaveOrUpdate(perfectConvenience));
        if (perfectConvenience.getMaterialTemplateurl() == null) {
            perfectConvenience.setMaterialTemplate("无");
        } else {
            perfectConvenience.setMaterialTemplate("有");
        }
        return ReturnResult.result(this.managementService.updateById(perfectConvenience));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectConvenience byId = (PerfectConvenience) this.managementService.getById(id);
        byId.setFilePath(SetFilePathCommon.setPathVo(byId.getMaterialTemplateurl()));
        return R.ok(byId);
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String word) {
        List<PerfectConvenience> list;
        new ArrayList<>();
        if (null == word || "".equals(word)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(word);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

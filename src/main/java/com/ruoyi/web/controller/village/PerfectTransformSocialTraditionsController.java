package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectTransformSocialTraditions;
import com.ruoyi.web.service.PerfectTransformSocialTraditionsService;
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

@RequestMapping({"/village/transformSocial"})
@RestController
@Validated
/* loaded from: PerfectTransformSocialTraditionsController.class */
public class PerfectTransformSocialTraditionsController {
    @Autowired
    private PerfectTransformSocialTraditionsService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectTransformSocialTraditions perfectTransformSocialTraditions) {
        perfectTransformSocialTraditions.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectTransformSocialTraditions));
        return ReturnResult.result(this.managementService.save(perfectTransformSocialTraditions));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectTransformSocialTraditions perfectTransformSocialTraditions) {
        perfectTransformSocialTraditions.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectTransformSocialTraditions));
        return ReturnResult.result(this.managementService.updateById(perfectTransformSocialTraditions));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectTransformSocialTraditions byId = (PerfectTransformSocialTraditions) this.managementService.getById(id);
        byId.setFilePath(SetFilePathCommon.setPathVo(byId.getFile()));
        return R.ok(byId);
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord) {
        List<PerfectTransformSocialTraditions> list;
        new ArrayList<>();
        if (null == keyWord || "".equals(keyWord)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(keyWord);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

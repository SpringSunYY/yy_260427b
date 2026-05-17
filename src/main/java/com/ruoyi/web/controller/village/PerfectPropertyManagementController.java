package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectPropertyManagement;
import com.ruoyi.web.pojo.PropertyManagementDto;
import com.ruoyi.web.service.IPerfectPropertyManagementService;
import com.ruoyi.web.service.IPerfectShareholderRatioService;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/village/management"})
@RestController
/* loaded from: PerfectPropertyManagementController.class */
public class PerfectPropertyManagementController extends BaseController {
    @Autowired
    private IPerfectPropertyManagementService perfectPropertyManagementService;
    @Autowired
    private IPerfectShareholderRatioService perfectShareholderRatioService;

    @PostMapping({"add"})
    public R Add(@RequestBody PropertyManagementDto propertyManagementDto) {
        propertyManagementDto.setDataUpload(SetFilePathCommon.fileSaveOrUpdate(propertyManagementDto));
        return R.ok(this.perfectPropertyManagementService.saveDto(propertyManagementDto));
    }

    @PostMapping({"delete"})
    public R<String> delete(@RequestParam List<String> ids) {
        if (new PropertyManagementDto().getDataUpload() != null) {
            SetFilePathCommon.removeRedisKey(this.perfectPropertyManagementService, ids);
        }
        return R.ok(this.perfectPropertyManagementService.removeDto(ids));
    }

    @PostMapping({"update"})
    public R<String> update(@RequestBody PropertyManagementDto propertyManagementDto) {
        propertyManagementDto.setDataUpload(SetFilePathCommon.fileSaveOrUpdate(propertyManagementDto));
        return R.ok(this.perfectPropertyManagementService.updateDto(propertyManagementDto));
    }

    @GetMapping({"getInfo"})
    public R<PropertyManagementDto> GetInfo(@RequestParam("id") String id) {
        PropertyManagementDto propertyManagementDto = this.perfectPropertyManagementService.getByID(id);
        propertyManagementDto.setFilePath(SetFilePathCommon.setPathVo(propertyManagementDto.getDataUpload()));
        return R.ok(propertyManagementDto);
    }

    @GetMapping({"list"})
    public TableDataInfo getlist(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String word) {
        List<PerfectPropertyManagement> list;
        new ArrayList<>();
        if (null == word || "".equals(word)) {
            list = this.perfectPropertyManagementService.list();
        } else {
            list = this.perfectPropertyManagementService.listByKeyWord(word);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

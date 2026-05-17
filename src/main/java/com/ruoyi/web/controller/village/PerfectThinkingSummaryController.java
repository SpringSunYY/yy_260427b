package com.ruoyi.web.controller.village;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.DTO.PerfectThinkingSummaryDTO;
import com.ruoyi.web.pojo.PerfectThinkingSummary;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import com.ruoyi.web.service.PerfectThinkingSummaryService;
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

@RequestMapping({"/village/thinking"})
@RestController
@Validated
/* loaded from: PerfectThinkingSummaryController.class */
public class PerfectThinkingSummaryController {
    @Autowired
    private PerfectThinkingSummaryService managementService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectThinkingSummaryDTO perfectThinkingSummary) {
        perfectThinkingSummary.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectThinkingSummary));
        return ReturnResult.result(this.managementService.save(perfectThinkingSummary));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectThinkingSummaryDTO perfectThinkingSummary) {
        perfectThinkingSummary.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectThinkingSummary));
        return ReturnResult.result(this.managementService.updateById(perfectThinkingSummary));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectThinkingSummaryDTO dto = new PerfectThinkingSummaryDTO();
        PerfectThinkingSummary byId = (PerfectThinkingSummary) this.managementService.getById(id);
        List<FileUploadVo> vos = SetFilePathCommon.setPathVo(byId.getFile());
        BeanUtil.copyProperties(byId, dto, new String[0]);
        dto.setFilePath(vos);
        return R.ok(dto);
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord) {
        List<PerfectThinkingSummary> list;
        new ArrayList<>();
        if (null == keyWord || "".equals(keyWord)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(keyWord);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

package com.ruoyi.web.controller.village;

import com.baomidou.mybatisplus.extension.api.R;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.common.ReturnResult;
import com.ruoyi.web.common.SetFilePathCommon;
import com.ruoyi.web.pojo.PerfectCreateThreeZeros;
import com.ruoyi.web.service.PerfectCreateThreeZerosService;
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

@RequestMapping({"/village/threeZeros"})
@Validated
@RestController
/* loaded from: PerfectCreateThreeZerosController.class */
public class PerfectCreateThreeZerosController extends BaseController {
    @Autowired
    private PerfectCreateThreeZerosService managementService;
    @Autowired
    private ISysUserService userService;

    @PostMapping({"add"})
    public R buildingAdd(@RequestBody PerfectCreateThreeZeros perfectCreateThreeZeros) {
        Long userId = getUserId();
        perfectCreateThreeZeros.setCreateMan(userId);
        perfectCreateThreeZeros.setFinallyUpdateMan(userId);
        perfectCreateThreeZeros.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectCreateThreeZeros));
        return ReturnResult.result(this.managementService.save(perfectCreateThreeZeros));
    }

    @PostMapping({"remove"})
    public R buildingRemove(@RequestParam("ids") List<String> ids) {
        SetFilePathCommon.removeRedisKey(this.managementService, ids);
        return ReturnResult.result(this.managementService.removeByIds(ids));
    }

    @PostMapping({"update"})
    public R buildingUpdate(@RequestBody PerfectCreateThreeZeros perfectCreateThreeZeros) {
        perfectCreateThreeZeros.setFinallyUpdateMan(getUserId());
        perfectCreateThreeZeros.setFile(SetFilePathCommon.fileSaveOrUpdate(perfectCreateThreeZeros));
        return ReturnResult.result(this.managementService.updateById(perfectCreateThreeZeros));
    }

    @GetMapping({"getInfo"})
    public R buildingGetInfo(@RequestParam("id") String id) {
        PerfectCreateThreeZeros byId = (PerfectCreateThreeZeros) this.managementService.getById(id);
        SysUser createMan = this.userService.selectUserById(byId.getCreateMan());
        SysUser updateMan = this.userService.selectUserById(byId.getFinallyUpdateMan());
        byId.setCreateName(createMan.getUserName());
        byId.setUpdateName(updateMan.getUserName());
        byId.setFilePath(SetFilePathCommon.setPathVo(byId.getFile()));
        return R.ok(byId);
    }

    @GetMapping({"list"})
    public TableDataInfo buildingGetInfo(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "10") int pageSize, @RequestParam(required = false) String keyWord) {
        List<PerfectCreateThreeZeros> list;
        new ArrayList<>();
        if (null == keyWord || "".equals(keyWord)) {
            list = this.managementService.list();
        } else {
            list = this.managementService.listByKeyWord(keyWord);
        }
        return new TableDataInfo((List) list.stream().skip((long) ((pageNum - 1) * pageSize)).limit((long) pageSize).collect(Collectors.toList()), list.size(), 200);
    }
}

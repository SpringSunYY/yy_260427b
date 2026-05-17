package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.domain.R;
import com.ruoyi.web.pojo.DTO.WeiXingUserVo;
import com.ruoyi.web.service.SmartPartyBuildingService;
import java.text.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/index"})
@RestController
/* loaded from: SmartPartyBuildingController.class */
public class SmartPartyBuildingController {
    @Autowired
    private SmartPartyBuildingService smartPartyBuildingService;

    @GetMapping({"/index"})
    public R index() throws ParseException {
        return R.ok(this.smartPartyBuildingService.selectErpDtoIndex());
    }

    @PostMapping({"/code"})
    public R code(@RequestParam("code") String code) {
        return R.ok(this.smartPartyBuildingService.selectPhone(code));
    }

    @PostMapping({"/user"})
    public R user(@RequestBody WeiXingUserVo weiXingUserVo) {
        return R.ok(this.smartPartyBuildingService.selectUser(weiXingUserVo));
    }
}

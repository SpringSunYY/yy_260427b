package com.ruoyi.web.controller.village;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.web.pojo.PerfectSurvey;
import com.ruoyi.web.service.PerfectSurveyService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/survey"})
@RestController
/* loaded from: PerfectSurveyController.class */
public class PerfectSurveyController extends BaseController {
    @Autowired
    private PerfectSurveyService perfectSurveyService;

    @PostMapping({"/add"})
    public R surveyAdd(@RequestBody PerfectSurvey perfectSurvey) {
        this.perfectSurveyService.save(perfectSurvey);
        return R.ok(perfectSurvey);
    }

    @PostMapping({"/update"})
    public R surveyUpdate(@RequestBody PerfectSurvey perfectSurvey) {
        this.perfectSurveyService.updateById(perfectSurvey);
        return R.ok(perfectSurvey);
    }

    @PostMapping({"/remove"})
    public R surveyRemove(@RequestParam("is") String id) {
        this.perfectSurveyService.removeById(id);
        return R.ok();
    }

    @GetMapping({"/list"})
    public TableDataInfo surveySelect() {
        List<PerfectSurvey> list = this.perfectSurveyService.list();
        return new TableDataInfo(list, list.size(), 200);
    }
}

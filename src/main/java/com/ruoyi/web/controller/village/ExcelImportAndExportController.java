package com.ruoyi.web.controller.village;

import com.alibaba.excel.EasyExcel;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.web.common.ExcelDataListener;
import com.ruoyi.web.pojo.PerfectBuildingManagement;
import com.ruoyi.web.pojo.PerfectBusinessManagement;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.pojo.PerfectPeopleManagement;
import com.ruoyi.web.service.IPerfectBuildingManagementService;
import com.ruoyi.web.service.IPerfectPartyService;
import com.ruoyi.web.service.PerfectBusinessManagementService;
import com.ruoyi.web.service.PerfectPeopleManagementService;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping({"importOrExport"})
@RestController
/* loaded from: ExcelImportAndExportController.class */
public class ExcelImportAndExportController {
    @Autowired
    private IPerfectPartyService iPerfectPartyService;
    @Autowired
    private IPerfectBuildingManagementService iPerfectBuildingManagementService;
    @Autowired
    private PerfectBusinessManagementService perfectBusinessManagementService;
    @Autowired
    private PerfectPeopleManagementService perfectPeopleManagementService;
    @Autowired
    private ResourceLoader resourceLoader;

    @PostMapping
    public R importExcel(@RequestParam("file") MultipartFile file, @RequestHeader("type") String type) throws IOException {
        InputStream inputStream = file.getInputStream();
        if ("1".equals(type)) {
            EasyExcel.read(inputStream, PerfectParty.class, new ExcelDataListener(this.iPerfectPartyService, type)).sheet().headRowNumber(2).doRead();
        } else if ("2".equals(type)) {
            EasyExcel.read(inputStream, PerfectBuildingManagement.class, new ExcelDataListener(this.iPerfectBuildingManagementService, type)).sheet().headRowNumber(2).doRead();
        } else if ("3".equals(type)) {
            EasyExcel.read(inputStream, PerfectBusinessManagement.class, new ExcelDataListener(this.perfectBusinessManagementService, type)).sheet().headRowNumber(2).doRead();
        } else if (!"4".equals(type)) {
            return R.fail("type参数异常,合法值为1/2/3/4");
        } else {
            EasyExcel.read(inputStream, PerfectPeopleManagement.class, new ExcelDataListener(this.perfectPeopleManagementService, type)).sheet().headRowNumber(2).doRead();
        }
        return R.ok("上传成功");
    }

    @GetMapping
    public ResponseEntity<Resource> export(@RequestHeader String type) throws UnsupportedEncodingException {
        String fileName = null;
        if ("1".equals(type)) {
            fileName = "classpath:temp/党员管理导入模板.xlsx";
        } else if ("2".equals(type)) {
            fileName = "classpath:temp/楼房管理导入模板.xlsx";
        } else if ("3".equals(type)) {
            fileName = "classpath:temp/企业管理导入模板.xlsx";
        } else if ("4".equals(type)) {
            fileName = "classpath:temp/人员管理导入模板.xlsx";
        }
        Resource resource = this.resourceLoader.getResource(fileName);
        return ResponseEntity.ok().header("Content-Disposition", new String[]{"attachment; filename=" + URLEncoder.encode(resource.getFilename(), StandardCharsets.UTF_8.toString())}).body(resource);
    }
}

package com.ruoyi.web.common;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import com.alibaba.excel.util.ListUtils;
import com.ruoyi.web.pojo.PerfectBuildingManagement;
import com.ruoyi.web.pojo.PerfectBusinessManagement;
import com.ruoyi.web.pojo.PerfectParty;
import com.ruoyi.web.pojo.PerfectPeopleManagement;
import com.ruoyi.web.service.IPerfectBuildingManagementService;
import com.ruoyi.web.service.IPerfectPartyService;
import com.ruoyi.web.service.PerfectBusinessManagementService;
import com.ruoyi.web.service.PerfectPeopleManagementService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: ExcelDataListener.class */
public class ExcelDataListener implements ReadListener {
    private static final Logger log = LoggerFactory.getLogger(ExcelDataListener.class);
    private static final int BATCH_COUNT = 100;
    private IPerfectPartyService perfectPartyService;
    private IPerfectBuildingManagementService iPerfectBuildingManagementService;
    private PerfectBusinessManagementService perfectBusinessManagementService;
    private PerfectPeopleManagementService perfectPeopleManagementService;
    private String type;
    private List<PerfectParty> perfectPartyList = new ArrayList<>();
    private List<PerfectBuildingManagement> perfectBuildingManagementList = new ArrayList<>();
    private List<PerfectBusinessManagement> perfectBusinessManagementList = new ArrayList<>();
    private List<PerfectPeopleManagement> perfectPeopleManagementList = new ArrayList<>();
    private List<Object> cachedDataList = ListUtils.newArrayListWithExpectedSize((int) BATCH_COUNT);

    public ExcelDataListener(IPerfectPartyService perfectPartyService, String type) {
        this.perfectPartyService = perfectPartyService;
        this.type = type;
    }

    public ExcelDataListener(IPerfectBuildingManagementService iPerfectBuildingManagementService, String type) {
        this.iPerfectBuildingManagementService = iPerfectBuildingManagementService;
        this.type = type;
    }

    public ExcelDataListener(PerfectBusinessManagementService perfectBusinessManagementService, String type) {
        this.perfectBusinessManagementService = perfectBusinessManagementService;
        this.type = type;
    }

    public ExcelDataListener(PerfectPeopleManagementService perfectPeopleManagementService, String type) {
        this.perfectPeopleManagementService = perfectPeopleManagementService;
        this.type = type;
    }

    public void invoke(Object data, AnalysisContext analysisContext) {
        this.cachedDataList.add(data);
        if (this.cachedDataList.size() >= BATCH_COUNT) {
            saveData(this.cachedDataList, this.type);
            this.cachedDataList = ListUtils.newArrayListWithExpectedSize((int) BATCH_COUNT);
        }
    }

    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        saveData(this.cachedDataList, this.type);
        log.info("所有数据解析完成！");
    }

    private void saveData(List<Object> list, String type) {
        if ("1".equals(type)) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                this.perfectPartyList.add((PerfectParty) it.next());
            }
            this.perfectPartyService.saveBatch(this.perfectPartyList);
        } else if ("2".equals(type)) {
            Iterator<Object> it2 = list.iterator();
            while (it2.hasNext()) {
                this.perfectBuildingManagementList.add((PerfectBuildingManagement) it2.next());
            }
            this.iPerfectBuildingManagementService.saveBatch(this.perfectBuildingManagementList);
        } else if ("3".equals(type)) {
            Iterator<Object> it3 = list.iterator();
            while (it3.hasNext()) {
                this.perfectBusinessManagementList.add((PerfectBusinessManagement) it3.next());
            }
            this.perfectBusinessManagementService.saveBatch(this.perfectBusinessManagementList);
        } else if ("4".equals(type)) {
            Iterator<Object> it4 = list.iterator();
            while (it4.hasNext()) {
                PerfectPeopleManagement ement = (PerfectPeopleManagement) it4.next();
                if (null == ement.getEmigration() || "".equals(ement.getEmigration())) {
                    ement.setEmigration(ement.getEmigrationTime());
                    ement.setEmigrationTime(null);
                }
                this.perfectPeopleManagementList.add(ement);
            }
            this.perfectPeopleManagementService.saveBatch(this.perfectPeopleManagementList);
        } else {
            throw new RuntimeException("type参数异常,合法值为1/2/3/4");
        }
        this.perfectPartyList = null;
        this.perfectBuildingManagementList = null;
        this.perfectBusinessManagementList = null;
        this.perfectPeopleManagementList = null;
    }
}

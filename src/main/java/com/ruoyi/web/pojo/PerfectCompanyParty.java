package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/* loaded from: PerfectCompanyParty.class */
@Data
public class PerfectCompanyParty implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "上级组织ID")
    private String organization;
    @Excel(name = "组织全程")
    private String organizationName;
    @Excel(name = "组织简称")
    private String organizationNames;
    @Excel(name = "成立时间")
    private String establishDate;
    @Excel(name = "组织类别ID")
    private String organizationType;
    @Excel(name = "组织所在单位情况")
    private String organizationDetails;
    @Excel(name = "组织简介")
    private String organizationIntroduce;
    @Excel(name = "联系地址")
    private String organizationAddress;
    @Excel(name = "单位名称")
    private String companyName;
    @Excel(name = "单位类别")
    private String companyType;
    @Excel(name = "单位建立党组织情况")
    private String companyOrganizationDetails;
    @Excel(name = "是否显示", readConverterExp = "0=：是，1：否")
    private Integer state;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;
    @TableField(exist = false)
    private Integer count;
}

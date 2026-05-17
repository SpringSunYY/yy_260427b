package com.ruoyi.web.pojo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import javax.validation.constraints.NotNull;

/* loaded from: PerfectParty.class */
@Data
public class PerfectParty implements Serializable {
    @ExcelIgnore
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "党员姓名")
    @NotNull
    @ExcelProperty({"姓名"})
    private String name;
    @Excel(name = "手机号")
    @NotNull
    @ExcelProperty({"手机号"})
    private String phone;
    @Excel(name = "身份证号")
    @ExcelProperty({"身份证号"})
    private String cardId;
    @Excel(name = "性别")
    @NotNull
    @ExcelProperty({"性别"})
    private String gender;
    @Excel(name = "字典项nation：民族ID")
    @NotNull
    @ExcelProperty({"民族"})
    private String race;
    @Excel(name = "家庭地址")
    @ExcelProperty({"家庭住址"})
    private String address;
    @Excel(name = "出身日期")
    @ExcelProperty({"出生时间"})
    private String birthTime;
    @Excel(name = "字典项diploma：学历ID")
    @ExcelProperty({"学历"})
    private String education;
    @ExcelProperty({"籍贯"})
    private String nationality;
    @Excel(name = "是否台湾籍")
    @ExcelProperty({"是否台湾籍(是/否)"})
    private String nativeState;
    @Excel(name = "字典项position：工作岗位ID")
    @ExcelProperty({"工作岗位"})
    private String position;
    @Excel(name = "是否退休")
    @ExcelProperty({"是否退休(是/否)"})
    private String retireState;
    @Excel(name = "字典项party：党员状态ID")
    @ExcelProperty({"状态"})
    private String userState;
    @Excel(name = "照片路径")
    private String photoUrl;
    @Excel(name = "字典项organization：所属组织ID")
    @ExcelProperty({"所属组织"})
    private String organization;
    @Excel(name = "字典项post：职务ID")
    @ExcelProperty({"职务"})
    private String post;
    @Excel(name = "字典项category：人员类别ID")
    @NotNull
    @ExcelProperty({"人员类别"})
    private String category;
    @Excel(name = "申请入党时间")
    @ExcelProperty({"申请入党时间"})
    private String applyJoinDate;
    @Excel(name = "入党时间")
    @ExcelProperty({"入党时间"})
    private String joinDate;
    @Excel(name = "转正时间")
    @ExcelProperty({"转正时间"})
    private String formalDate;
    @Excel(name = "党籍状态")
    @ExcelProperty({"党籍状态(正常/停止党籍)"})
    private String state;
    @Excel(name = "是否失联")
    @ExcelProperty({"是否失联(是/否)"})
    private String contactState;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;

}

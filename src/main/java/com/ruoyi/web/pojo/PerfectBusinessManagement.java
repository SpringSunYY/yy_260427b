package com.ruoyi.web.pojo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/* loaded from: PerfectBusinessManagement.class */
@Data
public class PerfectBusinessManagement implements Serializable {
    @ExcelIgnore
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "企业名称")
    @NotNull
    @ExcelProperty({"企业名称"})
    @Size(max = 200, message = "企业名称最长为200个字符且不能为空")
    private String name;
    @Excel(name = "统一社会信用代码")
    @NotNull
    @ExcelProperty({"统一社会信用代码"})
    @Size(max = 200, message = "统一社会信用代码最长为200个字符且不能为空")
    private String unifiedSocialCreditCode;
    @Excel(name = "法定代表人")
    @NotNull
    @ExcelProperty({"法定代表人"})
    @Size(max = 200, message = "法定代表人最长为200个字符且不能为空")
    private String legalRepresentative;
    @Excel(name = "经营状态")
    @NotNull
    @ExcelProperty({"经营状态"})
    @Size(max = 200, message = "经营状态最长为200个字符且不能为空")
    private String manageType;
    @Excel(name = "成立日期", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @NotNull
    @ExcelProperty({"成立时间"})
    @Size(max = 200, message = "成立日期最长为200个字符且不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String establishTime;
    @Excel(name = "行政区划")
    @NotNull
    @ExcelProperty({"行政区划"})
    @Size(max = 200, message = "行政区划最长为200个字符且不能为空")
    private String administrativeDivision;
    @Excel(name = "注册资本")
    @NotNull
    @ExcelProperty({"注册资本(万元)"})
    @Size(max = 200, message = "注册资本最长为200个字符且不能为空")
    private String registeredCapital;
    @Excel(name = "实缴资本")
    @NotNull
    @ExcelProperty({"实缴资本(万元)"})
    @Size(max = 200, message = "实缴资本最长为200个字符且不能为空")
    private String contributedCapital;
    @Excel(name = "企业类型")
    @NotNull
    @ExcelProperty({"企业类型"})
    @Size(max = 200, message = "企业类型最长为200个字符且不能为空")
    private String typeOfEnterprise;
    @Excel(name = "所属行业")
    @NotNull
    @ExcelProperty({"所属行业"})
    @Size(max = 200, message = "所属行业最长为200个字符且不能为空")
    private String industryInvolved;
    @Excel(name = "工商注册号")
    @NotNull
    @ExcelProperty({"工商注册号"})
    @Size(max = 200, message = "工商注册号最长为200个字符且不能为空")
    private String businessRegistrationNumber;
    @Excel(name = "组织机构代码")
    @NotNull
    @ExcelProperty({"组织机构代码"})
    @Size(max = 200, message = "组织机构代码最长为200个字符且不能为空")
    private String organizingInstitutionBarCode;
    @Excel(name = "纳税人识别号")
    @NotNull
    @ExcelProperty({"纳税人识别号"})
    @Size(max = 200, message = "纳税人识别号最长为200个字符且不能为空")
    private String taxpayerNumber;
    @Excel(name = "纳税人资质")
    @NotNull
    @ExcelProperty({"纳税人资质"})
    @Size(max = 200, message = "纳税人资质最长为200个字符且不能为空")
    private String taxpayerCertification;
    @Excel(name = "营业期限")
    @NotNull
    @ExcelProperty({"营业期限"})
    @Size(max = 200, message = "营业期限最长为200个字符且不能为空")
    private String businessTerm;
    @Excel(name = "核准日期", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @NotNull
    @ExcelProperty({"核准日期"})
    @Size(max = 200, message = "核准日期最长为200个字符且不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String examineTime;
    @Excel(name = "登记机关")
    @NotNull
    @ExcelProperty({"登记机关"})
    @Size(max = 200, message = "登记机关最长为200个字符且不能为空")
    private String registrationAuthority;
    @Excel(name = "从业人数")
    @NotNull
    @ExcelProperty({"从业人数(人)"})
    @Size(max = 200, message = "从业人数最长为200个字符且不能为空")
    private String employeesNumber;
    @Excel(name = "曾用名")
    @ExcelProperty({"曾用名"})
    @Size(max = 200, message = "曾用名最长为200个字符且不能为空")
    private String lastName;
    @Excel(name = "注册地址")
    @NotNull
    @ExcelProperty({"注册地址"})
    @Size(max = 200, message = "注册地址最长为200个字符且不能为空")
    private String registerAddress;
    @Excel(name = "经营范围")
    @NotNull
    @ExcelProperty({"经营范围"})
    @Size(max = 4096, message = "经营范围最长为4096个字符且不能为空")
    private String businessScope;
    @Excel(name = "企业介绍")
    @ExcelProperty({"企业介绍"})
    @Size(max = 4096, message = "企业介绍最长为4096个字符")
    private String businessIntroduce;
    @Size(max = 4096, message = "备注最长为4096个字符")
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

}

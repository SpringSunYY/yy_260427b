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

/* loaded from: PerfectPeopleManagement.class */
@Data
public class PerfectPeopleManagement implements Serializable {
    @ExcelIgnore
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "姓名")
    @NotNull(message = "姓名不能为空")
    @ExcelProperty({"姓名"})
    private String name;
    @Excel(name = "性别")
    @NotNull(message = "性别不能为空")
    @ExcelProperty({"性别"})
    private String sex;
    @Excel(name = "民族")
    @NotNull(message = "民族不能为空")
    @ExcelProperty({"民族"})
    private String nation;
    @Excel(name = "国籍")
    @NotNull(message = "国籍不能为空")
    @ExcelProperty({"国籍"})
    private String nationality;
    @Excel(name = "身份证号码")
    @NotNull(message = "身份证号码不能为空")
    @ExcelProperty({"身份证号"})
    private String idCard;
    @Excel(name = "出生年月")
    @NotNull(message = "出生年月不能为空")
    @ExcelProperty({"出生年月"})
    private String birthday;
    @Excel(name = "文化程度")
    @NotNull(message = "文化程度不能为空")
    @ExcelProperty({"文化程度"})
    private String standardOfCulture;
    @Excel(name = "婚姻状态")
    @NotNull(message = "婚姻状态不能为空")
    @ExcelProperty({"婚姻状况"})
    private String maritalStatus;
    @Excel(name = "父亲")
    @ExcelProperty({"父亲"})
    private String father;
    @Excel(name = "父亲身份证号码")
    @ExcelProperty({"父亲身份证号"})
    private String fatherIdCard;
    @Excel(name = "母亲")
    @ExcelProperty({"母亲"})
    private String mather;
    @Excel(name = "母亲身份证号码")
    @ExcelProperty({"母亲身份证号"})
    private String matherIdCard;
    @Excel(name = "户主关系")
    @ExcelProperty({"户主关系"})
    private String householdRelationship;
    @Excel(name = "户口性质")
    @ExcelProperty({"户口性质"})
    private String registerType;
    @Excel(name = "户籍地")
    @ExcelProperty({"户籍地"})
    private String placeOfDomicile;
    @Excel(name = "现居地")
    @ExcelProperty({"现居地"})
    private String presentAddress;
    @Excel(name = "联系电话")
    @ExcelProperty({"联系电话"})
    private String tel;
    @Excel(name = "职业")
    @ExcelProperty({"职业"})
    private String occupation;
    @Excel(name = "配偶")
    @ExcelProperty({"配偶"})
    private String mate;
    @Excel(name = "配偶身份证号码")
    @ExcelProperty({"配偶身份证号"})
    private String mateIdCard;
    @ExcelProperty({"迁出"})
    private String emigration;
    private String emigrationCause;
    @Excel(name = "迁出日期", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String emigrationTime;
    @Excel(name = "默认0 死亡 1")
    @ExcelProperty({"死亡"})
    private String die;
    @Excel(name = "死亡日期", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String dieTime;
    @ExcelProperty({"备注"})
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

}

package com.ruoyi.web.pojo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/* loaded from: PerfectBuildingManagement.class */
@Data
public class PerfectBuildingManagement implements Serializable {
    @ExcelIgnore
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "楼房户主")
    @NotNull
    @ExcelProperty({"楼房户主"})
    @Size(max = 10, message = "楼房户主最长为10个字符且不能为空")
    private String houseOwner;
    @Excel(name = "家庭人口")
    @NotNull
    @ExcelProperty({"家庭人口"})
    @Size(max = 10, message = "家庭人口最长为10个字符且不能为空")
    private String familyPopulation;
    @Excel(name = "所在位置")
    @NotNull
    @ExcelProperty({"所在位置"})
    @Size(max = 200, message = "家庭人口最长为200个字符且不能为空")
    private String address;
    @Excel(name = "使用权类型")
    @NotNull
    @ExcelProperty({"使用权类型"})
    @Size(max = 10, message = "使用权类型最长为10个字符且不能为空")
    private String useType;
    @Excel(name = "登记面积")
    @NotNull
    @ExcelProperty({"登记面积(㎡)"})
    @Size(max = 10, message = "登记面积最长为10个字符且不能为空")
    private String registeredArea;
    @Excel(name = "不予登记面积")
    @ExcelProperty({"不予登记面积(㎡)"})
    @Size(max = 10, message = "不予登记面积最长为10个字符")
    private String noRegisteredArea;
    @Excel(name = "独自使用面积")
    @ExcelProperty({"独自使用面积(㎡)"})
    @Size(max = 10, message = "独自使用面积最长为10个字符")
    private String exclusiveUseOfArea;
    @Excel(name = "共用分摊面积")
    @ExcelProperty({"共用分摊面积(㎡)"})
    @Size(max = 10, message = "共用分摊面积最长为10个字符")
    private String shareTheApportionedArea;
    @Excel(name = "原使用权人")
    @ExcelProperty({"原使用权人"})
    @Size(max = 10, message = "原使用权人最长为10个字符")
    private String formerlyUserMan;
    @Excel(name = "原土地证书号")
    @ExcelProperty({"原土地证书号"})
    @Size(max = 200, message = "原土地证书号最长为200个字符")
    private String formerlyLandDeedId;
    @Excel(name = "建造年份", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @ExcelProperty({"房屋建造年份"})
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Size(max = 10, message = "建造年份最长为10个字符")
    private Date constructionTime;
    @Excel(name = "房屋结构")
    @ExcelProperty({"房屋结构"})
    @Size(max = 50, message = "房屋结构最长为50个字符")
    private String construction;
    @Excel(name = "房产证编号")
    @ExcelProperty({"房产证编号"})
    @Size(max = 200, message = "房产证编号最长为200个字符")
    private String propertyOwnershipCertificateId;
    @Excel(name = "房屋照片")
    @Size(max = 200, message = "房屋照片最长为200个字符")
    private String photo;
    @ExcelProperty({"备注"})
    @Size(max = 200, message = "备注最长为200个字符")
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;
}

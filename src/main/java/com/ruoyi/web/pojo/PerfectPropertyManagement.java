package com.ruoyi.web.pojo;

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

/* loaded from: PerfectPropertyManagement.class */
@Data
public class PerfectPropertyManagement implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "产权名称")
    private String propertyName;
    @Excel(name = "产权性质")
    private String propertyRights;
    @Excel(name = "产权类型")
    private String propertyType;
    @Excel(name = "核资金额")
    private String fundingAmount;
    @Excel(name = "核资时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date verificationTime;
    @Excel(name = "理事会成员")
    private String council;
    @Excel(name = "监事会成员")
    private String supervisor;
    @Excel(name = "股东(成员)大会")
    private String shareholders;
    @Excel(name = "章程")
    private String charter;
    @Excel(name = "介绍")
    private String introduce;
    @Excel(name = "资料上传")
    private String dataUpload;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

}

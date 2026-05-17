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

/* loaded from: PerfectConvenience.class */
@Data
public class PerfectConvenience implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "办事名称")
    private String officeName;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date officeupdateTime;
    @Excel(name = "办事指南")
    private String text;
    @Excel(name = "是否上传材料")
    private String materialTemplate;
    @Excel(name = "材料模板上传路径")
    private String materialTemplateurl;
    @Excel(name = "上传人")
    private String uploaderId;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;

}

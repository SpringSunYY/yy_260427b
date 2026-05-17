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
import java.util.List;

/* loaded from: PerfectResearchProcess.class */
@Data
public class PerfectResearchProcess implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "调研类型")
    private String type;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "调研类型")
    private String title;
    @Excel(name = "调研时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String time;
    @Excel(name = "调研人")
    private String people;
    @Excel(name = "调研内容")
    private String text;
    @Excel(name = "资料")
    private String file;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

}

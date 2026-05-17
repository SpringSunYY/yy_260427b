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

/* loaded from: PerfectWork.class */
@Data
public class PerfectWork implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "工作类型")
    private String type;
    @Excel(name = "工作标题")
    private String title;
    @Excel(name = "落实时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String time;
    @Excel(name = "汇报人")
    private String people;
    @Excel(name = "工作内容")
    private String text;
    @Excel(name = "工作总结")
    private String summarize;
    @Excel(name = "资料上传")
    private String file;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;
}

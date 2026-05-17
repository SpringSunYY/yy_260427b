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

/* loaded from: PerfectRelief.class */
@Data
public class PerfectRelief implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "救助项目")
    private String project;
    @Excel(name = "救助对象")
    private String object;
    @Excel(name = "救助人数")
    private Long peopleNumber;
    @Excel(name = "救助金额")
    private String money;
    @Excel(name = "救助日期", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String time;
    @Excel(name = "救助内容")
    private String text;
    @Excel(name = "负责人")
    private String principal;
    @Excel(name = "资料")
    private String file;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;
}

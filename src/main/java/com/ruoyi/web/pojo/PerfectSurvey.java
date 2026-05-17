package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/* loaded from: PerfectSurvey.class */
@Data
public class PerfectSurvey implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "文本概况")
    private String survey;
    @Excel(name = "上次修改时间")
    private String surveyTime;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updatedTime;
}

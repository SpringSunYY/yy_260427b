package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;

/* loaded from: PerfectThinkingSummary.class */
@Data
public class PerfectThinkingSummary implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "总结类型")
    private String type;
    @Excel(name = "总结标题")
    private String title;
    @Excel(name = "总结时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String time;
    @Excel(name = "总结人")
    private String people;
    @Excel(name = "总结内容")
    private String text;
    @Excel(name = "资料")
    private String file;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;
}

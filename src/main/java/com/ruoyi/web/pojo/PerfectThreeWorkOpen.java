package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/* loaded from: PerfectThreeWorkOpen.class */
@Data
public class PerfectThreeWorkOpen implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "三务类型")
    private String type;
    private String period;
    @Excel(name = "标题")
    private String title;
    @Excel(name = "公开范围")
    private String scope;
    @Excel(name = "阶段总结")
    private String summarize;
    @Excel(name = "工作计划")
    private String plan;
    @Excel(name = "资料")
    private String file;
    @Excel(name = "0为公开 1 为不公开")
    private String status;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;
}

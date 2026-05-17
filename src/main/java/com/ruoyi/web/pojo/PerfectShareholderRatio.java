package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;

/* loaded from: PerfectShareholderRatio.class */
@Data
public class PerfectShareholderRatio implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "产权管理ID")
    private Long cqid;
    @Excel(name = "股东名称")
    private String shareholderName;
    @Excel(name = "股东占比")
    private String shareholderRatio;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;
}

package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/* loaded from: PerfectBacklog.class */
@Data
public class PerfectBacklog implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "事件标题")
    @NotNull
    @Size(max = 200, message = "事件标题最大长度为200个字符且不能为空")
    private String title;
    @Excel(name = "上报人")
    private String reportPerson;
    @Excel(name = "上报人名称")
    @TableField(exist = false)
    private String reportPersonName;
    @Excel(name = "上报时间")
    @NotNull
    @Size(max = 200, message = "上报时间最大长度为200个字符且不能为空")
    private String reportTime;
    @Excel(name = "上报事项")
    @NotNull
    @Size(max = 200, message = "上报事项最大长度为200个字符且不能为空")
    private String reportMatter;
    @Excel(name = "处理措施")
    private String treatmentMeasure;
    @Excel(name = "事项状态")
    private Integer treatmentStatus;
    @Excel(name = "是否显示 0 显示 1 不显示")
    private Integer status;
    @Excel(name = "汇报人")
    private Long reporter;
    @TableField(exist = false)
    private String reporterName;
    @Excel(name = "资料")
    private String file;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;

}

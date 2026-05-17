package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/* loaded from: PerfectDict.class */
@Data
public class PerfectDict implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "所属")
    private String dictState;
    @Excel(name = "字典值")
    private String dictValue;
    @Excel(name = "字典内容")
    private String dictContent;
    @Excel(name = "状态0：失效，1：启用")
    private Integer state;
    @Excel(name = "排序")
    private Integer sort;
    @Excel(name = "备注")
    private String remark;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;

}

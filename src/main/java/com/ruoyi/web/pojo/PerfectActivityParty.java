package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/* loaded from: PerfectActivityParty.class */
@Data
public class PerfectActivityParty implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "是否是主持人 0：是，1：否")
    private int hostState;
    @Excel(name = "是否是记录人 0：是，1：否")
    private int recordState;
    @Excel(name = "特色活动ID ")
    private String perfectActivityId;
    @Excel(name = "党员基本信息ID")
    private String perfectPartyId;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;

}

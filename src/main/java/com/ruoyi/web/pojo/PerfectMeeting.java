package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.web.pojo.VO.FileUploadVo;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* loaded from: PerfectMeeting.class */
@Data
public class PerfectMeeting implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "字典项catalogue：栏目ID")
    private String catalogue;
    @Excel(name = "地点")
    private String address;
    @Excel(name = "主题")
    private String theme;
    @Excel(name = "会议时间")
    private String meetingDate;
    @Excel(name = "要求")
    private String requirement;
    @Excel(name = "会议内容")
    private String content;
    @Excel(name = "主持人ID")
    private String hostId;
    @Excel(name = "记录人ID")
    private String recordId;
    @Excel(name = "人员")
    private String personnel;
    @Excel(name = "附件")
    private String file;
    @Excel(name = "状态（0：显示，1：不显示）")
    private int status;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;
    @Excel(name = "主持人ID")
    @TableField(exist = false)
    private List<PerfectParty> hostIdList;
    @Excel(name = "记录人ID")
    @TableField(exist = false)
    private List<PerfectParty> recordIdList;
    @Excel(name = "人员")
    @TableField(exist = false)
    private List<PerfectParty> partyList;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;

}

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

/* loaded from: PerfectOperate.class */
@Data
public class PerfectOperate implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "模块名称")
    private String name;
    @Excel(name = "模块标识")
    private String type;
    @Excel(name = "照片路径")
    private String file;
    @Excel(name = "上传时间")
    private String fileTime;
    @Excel(name = "序号")
    private Long orderNumber;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @TableField(exist = false)
    private String files;
}

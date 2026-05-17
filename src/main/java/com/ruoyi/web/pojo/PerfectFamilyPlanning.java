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
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/* loaded from: PerfectFamilyPlanning.class */
@Data
public class PerfectFamilyPlanning implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "栏目类型")
    @NotNull
    @Size(max = 200, message = "栏目类型最长为200个字符且不能为空")
    private String type;
    @Excel(name = "栏目标题")
    @NotNull
    @Size(max = 200, message = "栏目标题最长为200个字符且不能为空")
    private String title;
    @Excel(name = "栏目内容")
    @NotNull
    @Size(max = 200, message = "栏目内容最长为200个字符且不能为空")
    private String text;
    @Excel(name = "0显示 1不显示")
    @NotNull
    @Size(max = 1, message = "是否显示最长为1个字符且不能为空")
    private Integer status;
    @Excel(name = "资料")
    private String file;
    private String remark;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

}

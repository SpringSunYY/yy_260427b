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

/* loaded from: PerfectCreateThreeZeros.class */
@Data
public class PerfectCreateThreeZeros implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "标题")
    @NotNull
    @Size(max = 200, message = "标题最长为200个字符且不能为空")
    private String title;
    @Excel(name = "三零内容")
    @NotNull
    @Size(max = 2048, message = "三零内容最长为2048个字符且不能为空")
    private String text;
    @Excel(name = "资料")
    @NotNull
    @Size(max = 200, message = "资料最长为200个字符且不能为空")
    private String file;
    @Excel(name = "创建人")
    private Long createMan;
    @Excel(name = "最后修改人")
    private Long finallyUpdateMan;
    @Excel(name = "是否显示0显示 1不显示")
    @NotNull
    @Size(max = 1, message = "是否显示0显示最长为200个字符且不能为空")
    private Integer status;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;
    @TableField(exist = false)
    private String updateName;
    @TableField(exist = false)
    private String createName;

}

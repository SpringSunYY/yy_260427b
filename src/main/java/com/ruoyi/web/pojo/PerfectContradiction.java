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

/* loaded from: PerfectContradiction.class */
@Data
public class PerfectContradiction implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @TableField(exist = false)
    private List<FileUploadVo> filePath;
    @Excel(name = "案件标题")
    @NotNull
    @Size(max = 200, message = "案件标题最长为200个字符且不能为空")
    private String title;
    @Excel(name = "案件来源")
    @NotNull
    @Size(max = 200, message = "案件来源最长为200个字符且不能为空")
    private String source;
    @Excel(name = "案件缘由")
    @NotNull
    @Size(max = 200, message = "案件缘由最长为200个字符且不能为空")
    private String reason;
    @Excel(name = "调节主体")
    @NotNull
    @Size(max = 200, message = "调节主体最长为200个字符且不能为空")
    private String body;
    @Excel(name = "进展情况")
    @NotNull
    @Size(max = 200, message = "进展情况最长为200个字符且不能为空")
    private String evolve;
    @Excel(name = "基本情况")
    @NotNull
    @Size(max = 200, message = "基本情况最长为200个字符且不能为空")
    private String basic;
    @Excel(name = "调节措施")
    @NotNull
    @Size(max = 200, message = "调节措施最长为200个字符且不能为空")
    private String measure;
    @Excel(name = "是否显示 0显示 1不显示")
    @NotNull
    @Size(max = 1, message = "是否显示最长为1个字符且不能为空")
    private String status;
    @Excel(name = "资料")
    @NotNull
    @Size(max = 200, message = "资料最长为200个字符且不能为空")
    private String file;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

}

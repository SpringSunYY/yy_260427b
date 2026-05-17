package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.validation.constraints.NotNull;

/* loaded from: PerfectLandscaping.class */
@Data
public class PerfectLandscaping implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "绿化覆盖面积 (单位公顷)")
    @NotNull(message = "绿化覆盖面积不能为空")
    private BigDecimal coverArea;
    @Excel(name = "绿化覆盖率 (%)")
    @NotNull(message = "绿化覆盖率不能为空")
    private BigDecimal fractionOfCoverage;
    @Excel(name = "绿地面积 (单位公顷)")
    @NotNull(message = "绿地面积不能为空")
    private BigDecimal area;
    @Excel(name = "绿地率")
    @NotNull(message = "绿地率不能为空")
    private BigDecimal greeningRate;
    @Excel(name = "公园绿地面积(单位公顷)")
    @NotNull(message = "公园绿地面积不能为空")
    private BigDecimal parkGreenArea;
    @Excel(name = "人均公园绿地面积(平方米/人)")
    @NotNull(message = "人均公园绿地面积不能为空")
    private BigDecimal perCapita;
    @Excel(name = "公园个数")
    @NotNull(message = "公园个数不能为空")
    private Long park;
    @Excel(name = "免费公园个数")
    @NotNull(message = "免费公园个数不能为空")
    private Long freePark;
    @Excel(name = "年份 yyyy")
    @NotNull(message = "年份不能为空")
    private String time;
    @TableField(fill = FieldFill.INSERT)
    private String createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private String updateTime;

}

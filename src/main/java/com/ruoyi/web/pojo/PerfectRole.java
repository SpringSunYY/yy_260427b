package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.entity.SysMenu;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* loaded from: PerfectRole.class */
@Data
public class PerfectRole implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "角色名称")
    private String name;
    @Excel(name = "角色状态", readConverterExp = "0=：启用，1：失效")
    private Long state;
    @Excel(name = "备注")
    private String remark;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;
    @Excel(name = "菜单")
    @TableField(exist = false)
    private List<SysMenu> menuList;
}

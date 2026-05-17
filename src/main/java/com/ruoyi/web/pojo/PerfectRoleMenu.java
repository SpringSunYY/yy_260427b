package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;

/* loaded from: PerfectRoleMenu.class */
@Data
public class PerfectRoleMenu implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "角色ID")
    private Long perfectRoleId;
    @Excel(name = "菜单ID")
    private Long perfectMenuId;
}

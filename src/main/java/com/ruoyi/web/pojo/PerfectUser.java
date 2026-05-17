package com.ruoyi.web.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/* loaded from: PerfectUser.class */
@Data
public class PerfectUser implements Serializable {
    @TableId(type = IdType.AUTO)
    private Long id;
    @Excel(name = "用户姓名")
    private String userName;
    @Excel(name = "性别", readConverterExp = "0=：男，1：女")
    private String userSex;
    @Excel(name = "所属角色ID")
    private String userRole;
    @Excel(name = "密码")
    private String password;
    @Excel(name = "手机号")
    private String phonenumber;
    @Excel(name = "头像")
    private String avatar;
    @Excel(name = "用户状态")
    private Integer state;
    @Excel(name = "最后登录时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date loginDate;
    @Excel(name = "备注")
    private String remark;
    @Excel(name = "创建时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;
    @Excel(name = "更新时间", width = 30.0d, dateFormat = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updatedTime;
    @Excel(name = "用户类型")
    private String userType;
}

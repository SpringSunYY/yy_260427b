//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.mapper.SysUserRoleMapper;
import com.ruoyi.web.mapper.PerfectUserMapper;
import com.ruoyi.web.pojo.PerfectUser;
import com.ruoyi.web.service.IPerfectUserService;
import com.ruoyi.web.util.Util;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PerfectUserServiceImpl extends ServiceImpl<PerfectUserMapper, PerfectUser> implements IPerfectUserService {
    private static final Logger log = LoggerFactory.getLogger(PerfectUserServiceImpl.class);
    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;
    @Autowired
    private PerfectUserMapper perfectUserMapper;

    public List<PerfectUser> perfectMeetingSelect(String userType) {
        LambdaQueryWrapper<PerfectUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PerfectUser::getUserType, userType);
        List<PerfectUser> list = this.perfectUserMapper.selectList(wrapper);
        return list.isEmpty() ? list : list.stream().sorted(Comparator.comparing(PerfectUser::getCreateTime).reversed()).collect(Collectors.toList());
    }

    public String perfectMeetingAdd(PerfectUser perfectUser) {
        String userName = perfectUser.getUserName();
        String s1 = Util.nameTest(userName);
        if (!"姓名检验合格".equals(s1)) {
            return "用户姓名" + s1;
        } else {
            String userSex = perfectUser.getUserSex();
            String s3 = Util.stringTest(userSex);
            if (!"长度符合规范".equals(s3)) {
                return "性别" + s3;
            } else {
                String userRole = perfectUser.getUserRole();
                if (null != userRole && !userRole.isEmpty()) {
                    String password = perfectUser.getPassword();
                    String s2 = Util.passwordTest(password);
                    if (!"长度符合规范".equals(s2)) {
                        return "密码" + s2;
                    } else {
                        perfectUser.setPassword(SecurityUtils.encryptPassword(password));
                        String phonenumber = perfectUser.getPhonenumber();
                        if (!"".equals(phonenumber) && null != phonenumber) {
                            String s = Util.phoneTest(phonenumber);
                            if (!"手机号码检验合格".equals(s)) {
                                return "手机号" + s;
                            }
                        }

                        String remark = perfectUser.getRemark();
                        if (!"".equals(remark) && null != remark) {
                            String s = Util.stringTest(remark);
                            if (!"长度符合规范".equals(s)) {
                                return "备注" + s;
                            }
                        }

                        String userType = perfectUser.getUserType();
                        if (!"".equals(userType) && null != userType) {
                            LambdaQueryWrapper<PerfectUser> wrapper = new LambdaQueryWrapper<>();
                            wrapper.eq(PerfectUser::getUserName, userName);
                            wrapper.eq(PerfectUser::getPhonenumber, phonenumber);
                            List<PerfectUser> perfectUsers = this.perfectUserMapper.selectList(wrapper);
                            if (perfectUsers.isEmpty()) {
                                this.perfectUserMapper.insert(perfectUser);
                                log.info("用户新增成功 {}", perfectUser);
                                return "新增成功";
                            } else {
                                return "用户名称或者手机号已存在，请重新操作！";
                            }
                        } else {
                            return "用户类型不能为空";
                        }
                    }
                } else {
                    return "所属角色不能为空！";
                }
            }
        }
    }

    public List<PerfectUser> perfectMeetingGetInfo(List<String> idList) {
        List<PerfectUser> list = new ArrayList<>();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectUser perfectUser = this.perfectUserMapper.selectById(id);
                list.add(perfectUser);
            }
        }

        return list;
    }

    public String perfectMeetingUpdate(PerfectUser perfectUser) {
        Long id = perfectUser.getId();
        String userName = perfectUser.getUserName();
        String s1 = Util.nameTest(userName);
        if (!"姓名检验合格".equals(s1)) {
            return "用户姓名" + s1;
        } else {
            String userSex = perfectUser.getUserSex();
            String s3 = Util.stringTest(userSex);
            if (!"长度符合规范".equals(s3)) {
                return "性别" + s3;
            } else {
                String userRole = perfectUser.getUserRole();
                if (null != userRole && !userRole.isEmpty()) {
                    String password = perfectUser.getPassword();
                    String s2 = Util.passwordTest(password);
                    if (!"长度符合规范".equals(s2)) {
                        return "密码" + s2;
                    } else {
                        perfectUser.setPassword(SecurityUtils.encryptPassword(password));
                        String phonenumber = perfectUser.getPhonenumber();
                        if (!"".equals(phonenumber) && null != phonenumber) {
                            String s = Util.phoneTest(phonenumber);
                            if (!"手机号码检验合格".equals(s)) {
                                return "手机号" + s;
                            }
                        }

                        String remark = perfectUser.getRemark();
                        if (!"".equals(remark) && null != remark) {
                            String s = Util.stringTest(remark);
                            if (!"长度符合规范".equals(s)) {
                                return "备注" + s;
                            }
                        }

                        String userType = perfectUser.getUserType();
                        if (!"".equals(userType) && null != userType) {
                            LambdaQueryWrapper<PerfectUser> wrapper = new LambdaQueryWrapper<>();
                            wrapper.eq(PerfectUser::getUserName, userName);
                            wrapper.eq(PerfectUser::getPhonenumber, phonenumber);
                            wrapper.ne(PerfectUser::getId, id);
                            List<PerfectUser> perfectUsers = this.perfectUserMapper.selectList(wrapper);
                            if (perfectUsers.isEmpty()) {
                                this.perfectUserMapper.updateById(perfectUser);
                                log.info("用户更新成功 {}", perfectUser);
                                return "更新成功";
                            } else {
                                return "提交参数错误，请重新操作！";
                            }
                        } else {
                            return "用户类型不能为空";
                        }
                    }
                } else {
                    return "所属角色不能为空！";
                }
            }
        }
    }

    public String perfectMeetingRemove(List<String> idList) {
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectUser perfectUser = (PerfectUser)this.perfectUserMapper.selectById(id);
                if (null == perfectUser) {
                    return "未发现该用户信息";
                }

                this.perfectUserMapper.deleteById(id);
                log.info("该用户删除成功 {}", id);
            }

            return "删除成功";
        } else {
            return "提交参数异常！";
        }
    }
}

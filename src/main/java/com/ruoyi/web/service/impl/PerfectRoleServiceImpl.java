//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.ruoyi.web.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.system.mapper.SysMenuMapper;
import com.ruoyi.web.mapper.PerfectRoleMapper;
import com.ruoyi.web.mapper.PerfectRoleMenuMapper;
import com.ruoyi.web.pojo.PerfectRole;
import com.ruoyi.web.pojo.PerfectRoleMenu;
import com.ruoyi.web.service.IPerfectRoleService;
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
public class PerfectRoleServiceImpl extends ServiceImpl<PerfectRoleMapper, PerfectRole> implements IPerfectRoleService {
    private static final Logger log = LoggerFactory.getLogger(PerfectRoleServiceImpl.class);
    @Autowired
    private PerfectRoleMapper perfectRoleMapper;
    @Autowired
    private PerfectRoleMenuMapper perfectRoleMenuMapper;
    @Autowired
    private SysMenuMapper sysMenuMapper;

    public List<PerfectRole> perfectMeetingSelect() {
        LambdaQueryWrapper<PerfectRole> wrapper = new LambdaQueryWrapper<>();
        List<PerfectRole> list = this.perfectRoleMapper.selectList(wrapper);
        if (list.isEmpty()) {
            return list;
        } else {
            for(PerfectRole perfectRole : list) {
                Long id = perfectRole.getId();
                List<SysMenu> list1 = new ArrayList<>();
                LambdaQueryWrapper<PerfectRoleMenu> wrapper1 = new LambdaQueryWrapper<>();
                wrapper1.eq(PerfectRoleMenu::getPerfectRoleId, id);

                for(PerfectRoleMenu perfectRoleMenu : this.perfectRoleMenuMapper.selectList(wrapper1)) {
                    Long perfectMenuId = perfectRoleMenu.getPerfectMenuId();
                    SysMenu sysMenu = this.sysMenuMapper.selectMenuById(perfectMenuId);
                    list1.add(sysMenu);
                }

                perfectRole.setMenuList(list1);
            }

            return list.stream().sorted(Comparator.comparing(PerfectRole::getCreateTime).reversed()).collect(Collectors.toList());
        }
    }

    public String perfectMeetingAdd(PerfectRole perfectRole) {
        String name = perfectRole.getName();
        String s1 = Util.nameTest(name);
        if (!"姓名检验合格".equals(s1)) {
            return "角色名称" + s1;
        } else {
            String remark = perfectRole.getRemark();
            if (!"".equals(remark) && null != remark) {
                String s = Util.stringTest(remark);
                if (!"长度符合规范".equals(s)) {
                    return "备注" + s;
                }
            }

            LambdaQueryWrapper<PerfectRole> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(PerfectRole::getName, name);
            List<PerfectRole> perfectRoles = this.perfectRoleMapper.selectList(wrapper);
            if (!perfectRoles.isEmpty()) {
                return "该角色已存在，请重新操作！";
            } else {
                this.perfectRoleMapper.insert(perfectRole);
                log.info("角色管理新增成功 {}", perfectRole);
                Long id = perfectRole.getId();
                List<SysMenu> menuList = perfectRole.getMenuList();
                if (!menuList.isEmpty()) {
                    for(SysMenu sysMenu : menuList) {
                        Long menuId = sysMenu.getMenuId();
                        PerfectRoleMenu perfectRoleMenu = new PerfectRoleMenu();
                        perfectRoleMenu.setPerfectRoleId(id);
                        perfectRoleMenu.setPerfectMenuId(menuId);
                        this.perfectRoleMenuMapper.insert(perfectRoleMenu);
                    }
                }

                return "新增成功";
            }
        }
    }

    public List<PerfectRole> perfectMeetingGetInfo(List<String> idList) {
        List<PerfectRole> list = new ArrayList<>();
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectRole perfectRole = this.perfectRoleMapper.selectById(id);
                LambdaQueryWrapper<PerfectRoleMenu> wrapper = new LambdaQueryWrapper<>();
                wrapper.eq(PerfectRoleMenu::getPerfectRoleId, id);
                List<PerfectRoleMenu> perfectRoleMenus = this.perfectRoleMenuMapper.selectList(wrapper);
                List<SysMenu> list1 = new ArrayList<>();

                for(PerfectRoleMenu perfectRoleMenu : perfectRoleMenus) {
                    Long perfectMenuId = perfectRoleMenu.getPerfectMenuId();
                    SysMenu sysMenu = this.sysMenuMapper.selectMenuById(perfectMenuId);
                    list1.add(sysMenu);
                }

                perfectRole.setMenuList(list1);
                list.add(perfectRole);
            }
        }

        return list;
    }

    public String perfectMeetingUpdate(PerfectRole perfectRole) {
        Long perfectRoleId = perfectRole.getId();
        String name = perfectRole.getName();
        String s1 = Util.nameTest(name);
        if (!"姓名检验合格".equals(s1)) {
            return "角色名称" + s1;
        } else {
            String remark = perfectRole.getRemark();
            if (!"".equals(remark) && null != remark) {
                String s = Util.stringTest(remark);
                if (!"长度符合规范".equals(s)) {
                    return "备注" + s;
                }
            }

            LambdaQueryWrapper<PerfectRole> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(PerfectRole::getName, name).ne(PerfectRole::getId, perfectRoleId);
            List<PerfectRole> perfectRoles = this.perfectRoleMapper.selectList(wrapper);
            if (!perfectRoles.isEmpty()) {
                return "该角色已存在，请重新操作！";
            } else {
                this.perfectRoleMapper.updateById(perfectRole);
                log.info("角色管理更新成功 {}", perfectRole);
                LambdaQueryWrapper<PerfectRoleMenu> wrapper1 = new LambdaQueryWrapper<>();
                wrapper1.eq(PerfectRoleMenu::getPerfectRoleId, perfectRoleId);
                this.perfectRoleMenuMapper.delete(wrapper1);
                log.info("原有角色菜单数据删除成功 {}", perfectRoleId);
                List<SysMenu> menuList = perfectRole.getMenuList();
                if (!menuList.isEmpty()) {
                    for(SysMenu sysMenu : menuList) {
                        Long menuId = sysMenu.getMenuId();
                        PerfectRoleMenu perfectRoleMenu = new PerfectRoleMenu();
                        perfectRoleMenu.setPerfectRoleId(perfectRoleId);
                        perfectRoleMenu.setPerfectMenuId(menuId);
                        this.perfectRoleMenuMapper.insert(perfectRoleMenu);
                    }
                }

                return "更新成功";
            }
        }
    }

    public String perfectMeetingRemove(List<String> idList) {
        if (!idList.isEmpty()) {
            for(String id : idList) {
                PerfectRole perfectRole = this.perfectRoleMapper.selectById(id);
                if (null == perfectRole) {
                    return "未发现该角色信息";
                }

                LambdaQueryWrapper<PerfectRoleMenu> wrapper1 = new LambdaQueryWrapper<>();
                wrapper1.eq(PerfectRoleMenu::getPerfectRoleId, id);
                this.perfectRoleMenuMapper.delete(wrapper1);
                log.info("原有角色菜单数据删除成功 {}", id);
                this.perfectRoleMapper.deleteById(id);
                log.info("该角色删除成功 {}", id);
            }

            return "删除成功";
        } else {
            return "提交参数异常！";
        }
    }
}

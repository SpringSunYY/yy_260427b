package com.ruoyi.web.controller.monitor;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysUserOnline;
import com.ruoyi.system.service.ISysUserOnlineService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/monitor/online"})
@RestController
/* loaded from: SysUserOnlineController.class */
public class SysUserOnlineController extends BaseController {
    @Autowired
    private ISysUserOnlineService userOnlineService;
    @Autowired
    private RedisCache redisCache;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('monitor:online:list')")
    public TableDataInfo list(String ipaddr, String userName) {
        Collection<String> keys = this.redisCache.keys("login_tokens:*");
        List<SysUserOnline> userOnlineList = new ArrayList<>();
        for (String key : keys) {
            LoginUser user = (LoginUser) this.redisCache.getCacheObject(key);
            if (!StringUtils.isNotEmpty(ipaddr) || !StringUtils.isNotEmpty(userName)) {
                if (StringUtils.isNotEmpty(ipaddr)) {
                    if (StringUtils.equals(ipaddr, user.getIpaddr())) {
                        userOnlineList.add(this.userOnlineService.selectOnlineByIpaddr(ipaddr, user));
                    }
                } else if (!StringUtils.isNotEmpty(userName) || !StringUtils.isNotNull(user.getUser())) {
                    userOnlineList.add(this.userOnlineService.loginUserToUserOnline(user));
                } else if (StringUtils.equals(userName, user.getUsername())) {
                    userOnlineList.add(this.userOnlineService.selectOnlineByUserName(userName, user));
                }
            } else if (StringUtils.equals(ipaddr, user.getIpaddr()) && StringUtils.equals(userName, user.getUsername())) {
                userOnlineList.add(this.userOnlineService.selectOnlineByInfo(ipaddr, userName, user));
            }
        }
        Collections.reverse(userOnlineList);
        userOnlineList.removeAll(Collections.singleton(null));
        return getDataTable(userOnlineList);
    }

    @Log(title = "在线用户", businessType = BusinessType.FORCE)
    @DeleteMapping({"/{tokenId}"})
    @PreAuthorize("@ss.hasPermi('monitor:online:forceLogout')")
    public AjaxResult forceLogout(@PathVariable String tokenId) {
        this.redisCache.deleteObject("login_tokens:" + tokenId);
        return success();
    }
}

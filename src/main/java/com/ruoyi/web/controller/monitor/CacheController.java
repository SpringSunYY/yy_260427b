package com.ruoyi.web.controller.monitor;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysCache;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.RedisServerCommands;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/monitor/cache"})
@RestController
/* loaded from: CacheController.class */
public class CacheController {
    @Autowired
    private RedisTemplate<String, String> redisTemplate;
    private static final List<SysCache> caches = new ArrayList<>();

    public CacheController() {
        caches.add(new SysCache("login_tokens:", "用户信息"));
        caches.add(new SysCache("sys_config:", "配置信息"));
        caches.add(new SysCache("sys_dict:", "数据字典"));
        caches.add(new SysCache("captcha_codes:", "验证码"));
        caches.add(new SysCache("repeat_submit:", "防重提交"));
        caches.add(new SysCache("rate_limit:", "限流处理"));
        caches.add(new SysCache("pwd_err_cnt:", "密码错误次数"));
    }

    @GetMapping
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    public AjaxResult getInfo() throws Exception {
        Properties info = this.redisTemplate.execute((RedisCallback<Properties>) RedisServerCommands::info);
        Properties commandStats = this.redisTemplate.execute((RedisCallback<Properties>) connection -> connection.info("commandstats"));
        Long dbSize = this.redisTemplate.execute(RedisServerCommands::dbSize);
        Map<String, Object> result = new HashMap<>(3);
        result.put("info", info);
        result.put("dbSize", dbSize);
        List<Map<String, String>> pieList = new ArrayList<>();
        Objects.requireNonNull(commandStats).stringPropertyNames().forEach(key -> {
            HashMap<String, String> hashMap = new HashMap<>(2);
            String property = commandStats.getProperty(key);
            hashMap.put("name", StringUtils.removeStart(key, "cmdstat_"));
            hashMap.put("value", StringUtils.substringBetween(property, "calls=", ",usec"));
            pieList.add(hashMap);
        });
        result.put("commandStats", pieList);
        return AjaxResult.success(result);
    }

    @GetMapping({"/getNames"})
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    public AjaxResult cache() {
        return AjaxResult.success(caches);
    }

    @GetMapping({"/getKeys/{cacheName}"})
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    public AjaxResult getCacheKeys(@PathVariable String cacheName) {
        return AjaxResult.success(this.redisTemplate.keys(cacheName + "*"));
    }

    @GetMapping({"/getValue/{cacheName}/{cacheKey}"})
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    public AjaxResult getCacheValue(@PathVariable String cacheName, @PathVariable String cacheKey) {
        return AjaxResult.success(new SysCache(cacheName, cacheKey, (String) this.redisTemplate.opsForValue().get(cacheKey)));
    }

    @DeleteMapping({"/clearCacheName/{cacheName}"})
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    public AjaxResult clearCacheName(@PathVariable String cacheName) {
        this.redisTemplate.delete(this.redisTemplate.keys(cacheName + "*"));
        return AjaxResult.success();
    }

    @DeleteMapping({"/clearCacheKey/{cacheKey}"})
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    public AjaxResult clearCacheKey(@PathVariable String cacheKey) {
        this.redisTemplate.delete(cacheKey);
        return AjaxResult.success();
    }

    @DeleteMapping({"/clearCacheAll"})
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    public AjaxResult clearCacheAll() {
        this.redisTemplate.delete(this.redisTemplate.keys("*"));
        return AjaxResult.success();
    }
}

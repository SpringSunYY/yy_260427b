package com.ruoyi.web.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/* loaded from: NewGlobalCorsConfig.class */
public class NewGlobalCorsConfig {
    public FilterRegistrationBean corsFilters() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOrigin("*");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        UrlBasedCorsConfigurationSource corsConfigurationSource = new UrlBasedCorsConfigurationSource();
        corsConfigurationSource.registerCorsConfiguration("/**", config);
        FilterRegistrationBean cors = new FilterRegistrationBean(new CorsFilter(corsConfigurationSource), new ServletRegistrationBean[0]);
        cors.setOrder(Integer.MIN_VALUE);
        return cors;
    }
}

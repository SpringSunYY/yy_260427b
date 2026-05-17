package com.ruoyi.web.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class ObjectMapperConfig {
     /*
    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        // 启用注释支持
        mapper.configure(JsonParser.Feature.ALLOW_COMMENTS, true);
        // 允许YAML风格的注释（#开头）
        mapper.configure(JsonParser.Feature.ALLOW_YAML_COMMENTS, true);
        // 允许单引号
        mapper.configure(JsonParser.Feature.ALLOW_SINGLE_QUOTES, true);
        // 允许未引用的字段名
        mapper.configure(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES, true);
        // 允许数值前导零
        mapper.configure(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS, true);
        // 允许反斜杠转义任意字符
        mapper.configure(JsonParser.Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER, true);

        return mapper;
    }*/
}

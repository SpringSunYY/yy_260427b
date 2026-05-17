package com.ruoyi.web.pojo;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "minio")
@Component
@Data
/* loaded from: MinioProperties.class */
public class MinioProperties {
    private String endpoint;
    private String httpsEndpoint;
    private String accessKey;
    private String secretKey;
    private String port;
}

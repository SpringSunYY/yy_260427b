package com.ruoyi.web.config;

import com.ruoyi.web.pojo.MinioProperties;
import io.minio.MinioClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
/* loaded from: MinioConfig.class */
public class MinioConfig {
    @Autowired
    private MinioProperties prop;

    @Bean
    public MinioClient minioClient() {
        return MinioClient.builder().endpoint(this.prop.getEndpoint()).credentials(this.prop.getAccessKey(), this.prop.getSecretKey()).build();
    }

    public MinioClient httpsMinioClient() {
        return MinioClient.builder().endpoint(this.prop.getHttpsEndpoint()).credentials(this.prop.getAccessKey(), this.prop.getSecretKey()).build();
    }
}

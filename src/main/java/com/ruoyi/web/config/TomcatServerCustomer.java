package com.ruoyi.web.config;

import org.apache.catalina.connector.Connector;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;

/* loaded from: TomcatServerCustomer.class */
public class TomcatServerCustomer implements WebServerFactoryCustomizer<TomcatServletWebServerFactory> {
    private Integer value;

    public void customize(TomcatServletWebServerFactory factory) {
        Connector http = new Connector("HTTP/1.1");
        http.setPort(this.value.intValue());
        factory.addAdditionalTomcatConnectors(new Connector[]{http});
    }
}

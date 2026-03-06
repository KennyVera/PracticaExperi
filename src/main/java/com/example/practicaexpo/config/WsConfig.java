package com.example.practicaexpo.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurer; // IMPORT CORREGIDO
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class WsConfig implements WsConfigurer { // AHORA USA "implements WsConfigurer"

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext ctx) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(ctx);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "tax")
    public DefaultWsdl11Definition defaultWsdl(XsdSchema taxSchema) {
        DefaultWsdl11Definition wsdl = new DefaultWsdl11Definition();
        wsdl.setPortTypeName("TaxPort");
        wsdl.setLocationUri("/ws");
        wsdl.setTargetNamespace("http://uteq.edu.ec/tax");
        wsdl.setSchema(taxSchema);
        return wsdl;
    }

    @Bean
    public XsdSchema taxSchema() {
        return new SimpleXsdSchema(new ClassPathResource("tax-service.xsd"));
    }
}
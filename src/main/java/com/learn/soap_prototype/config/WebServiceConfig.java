package com.learn.soap_prototype.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig {
	
	@Bean
	public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext applicationContext) {
		MessageDispatcherServlet servlet = new MessageDispatcherServlet();
		servlet.setApplicationContext(applicationContext);
		servlet.setTransformWsdlLocations(true); // Change WSDL URL location become dynamic, should be true in production
		return new ServletRegistrationBean<>(servlet, "/ws/*"); 
	}
	
	@Bean(name = "cif")
	public DefaultWsdl11Definition cifWsdl(XsdSchema cifSchema) {
		DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
		wsdl11Definition.setPortTypeName("CifPort");
		wsdl11Definition.setLocationUri("/ws");
		wsdl11Definition.setTargetNamespace("http://bank.com/cif");
		wsdl11Definition.setSchema(cifSchema);
		return wsdl11Definition;
	}
	
	@Bean
	public XsdSchema cifSchema() {
		ClassPathResource resource = new ClassPathResource("xsd/cif.xsd");

        if (!resource.exists()) {
            throw new IllegalStateException("cif.xsd not found in classpath (contract jar)");
        }

        return new SimpleXsdSchema(resource);
	}
	
	@Bean(name = "account")
	public DefaultWsdl11Definition accountWsdl(XsdSchema accountSchema) {
		DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
		wsdl11Definition.setPortTypeName("AccountPort");
		wsdl11Definition.setLocationUri("/ws");
		wsdl11Definition.setTargetNamespace("http://bank.com/account");
		wsdl11Definition.setSchema(accountSchema);
		return wsdl11Definition;
	}
	
	@Bean
	public XsdSchema accountSchema() {
		ClassPathResource resource = new ClassPathResource("xsd/account.xsd");

        if (!resource.exists()) {
            throw new IllegalStateException("account.xsd not found in classpath (contract jar)");
        }

        return new SimpleXsdSchema(resource);
	}
}

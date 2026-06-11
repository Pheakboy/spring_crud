package com.example.crud.config;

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

/**
 * Spring WS configuration.
 *
 * <ul>
 *   <li>{@code MessageDispatcherServlet} is registered at {@code /ws/*} — separate
 *       from Spring MVC's {@code DispatcherServlet} which continues to serve REST at
 *       {@code /api/v1/*}.</li>
 *   <li>{@code DefaultWsdl11Definition} auto-generates the WSDL from {@code student.xsd}
 *       and exposes it at {@code http://localhost:8080/ws/students.wsdl}.</li>
 * </ul>
 */
@EnableWs
@Configuration
public class WebServiceConfig {

    /**
     * Registers a dedicated Spring WS servlet at {@code /ws/*}.
     * {@code setTransformWsdlLocations(true)} rewrites the WSDL location to match the
     * actual request host/port, so clients always get a correct endpoint address.
     */
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    /**
     * Builds the WSDL automatically from {@code student.xsd}.
     * The bean name {@code "students"} becomes the WSDL file name:
     * {@code /ws/students.wsdl}.
     *
     * <p>Spring WS pairs elements whose names end with {@code Request} / {@code Response}
     * to generate one WSDL operation each (CreateStudent, GetStudent, GetAllStudents,
     * UpdateStudent, DeleteStudent).
     */
    @Bean(name = "students")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema studentsSchema) {
        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();
        definition.setPortTypeName("StudentsPort");
        definition.setLocationUri("/ws");
        definition.setTargetNamespace("http://example.com/student");
        definition.setSchema(studentsSchema);
        return definition;
    }

    /** Loads {@code student.xsd} from the classpath as the schema source. */
    @Bean
    public XsdSchema studentsSchema() {
        return new SimpleXsdSchema(new ClassPathResource("student.xsd"));
    }
}

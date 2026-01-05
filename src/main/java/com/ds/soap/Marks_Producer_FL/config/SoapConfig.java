package com.ds.soap.Marks_Producer_FL.config;

import com.ds.soap.Marks_Producer_FL.service.MarksServiceImpl;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapConfig {

    @Bean
    public EndpointImpl marksEndpoint(Bus bus, MarksServiceImpl impl) {
        EndpointImpl endpoint = new EndpointImpl(bus, impl);
        endpoint.publish("/marks");
        return endpoint;
    }

  }

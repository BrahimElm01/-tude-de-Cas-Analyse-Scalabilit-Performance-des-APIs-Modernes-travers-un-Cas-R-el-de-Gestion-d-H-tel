package com.hotel.config;

import org.apache.cxf.bus.spring.SpringBus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CxfConfig {
    
    @Bean(name = "cxf")
    public SpringBus springBus() {
        return new SpringBus();
    }
}


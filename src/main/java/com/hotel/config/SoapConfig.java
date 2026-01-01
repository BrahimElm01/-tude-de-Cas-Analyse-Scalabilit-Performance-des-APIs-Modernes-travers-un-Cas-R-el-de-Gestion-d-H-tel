package com.hotel.config;

import com.hotel.controller.soap.ReservationSoapService;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapConfig {
    
    @Autowired
    private Bus bus;
    
    @Autowired
    private ReservationSoapService reservationSoapService;
    
    @Bean
    public Endpoint reservationEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, reservationSoapService);
        endpoint.publish("/services/reservations");
        return endpoint;
    }
}


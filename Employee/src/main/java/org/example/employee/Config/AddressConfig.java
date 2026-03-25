package org.example.employee.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AddressConfig {

    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
}

package com.Gtech.ORDER_SERVICE.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ConfigurationBeans {
    @Bean
    RestClient getRestClientBean( ){
        return RestClient.builder().build();
    }
}

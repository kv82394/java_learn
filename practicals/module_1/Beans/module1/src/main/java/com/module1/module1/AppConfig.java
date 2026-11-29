package com.module1.module1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    OrderService orderService() {
        //some more logic
        return new OrderService();
    }
}

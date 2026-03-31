package com.untuk.eksepsion.config;

import com.untuk.eksepsion.dto.Counter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Counter counter(){
        return new Counter();
    }

}

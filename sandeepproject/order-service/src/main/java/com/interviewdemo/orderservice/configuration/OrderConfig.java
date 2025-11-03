package com.interviewdemo.orderservice.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.interviewdemo.orderservice.service.OrderService;

@Configuration
public class OrderConfig {
	@Bean
    public OrderService orderBean() {
        return new OrderService();
    }

    @Bean
    public ModelMapper modelMapperBean() {
        return new ModelMapper();
    }
}

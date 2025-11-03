package com.interviewdemo.userservice.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.interviewdemo.userservice.service.UserService;

@Configuration
public class UserConfig {
	
	@Bean
    public UserService userBean() {
        return new UserService();
    }

    @Bean
    public ModelMapper modelMapperBean() {
        return new ModelMapper();
    }
}

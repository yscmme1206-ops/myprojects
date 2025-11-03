package com.interviewdemo.userservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.interviewdemo.userservice.entity.User;
import com.interviewdemo.userservice.repository.UserRepo;
import com.interviewdemo.userservice.response.UserResponse;

@Service
public class UserService {
	
	    @Autowired
	    private UserRepo userRepo;

	    @Autowired
	    private ModelMapper mapper;

	    public List<UserResponse> getAllUserDetails() {
	        List<User> users = userRepo.getAllUserDetails();
	          List<UserResponse> usersResonseList= users.stream().map(user ->mapper.map(user, UserResponse.class)).collect(Collectors.toList());
	        		  //users.stream().map(user -> modelMapper.map(user, UserResponse.class))
                   // .collect(Collectors.toList());
	        return usersResonseList;
	    }

		
}

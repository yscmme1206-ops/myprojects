package com.interviewdemo.userservice.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.interviewdemo.userservice.entity.User;

@Repository
public class UserRepo {

	public List<User> getAllUserDetails() {
		
		List<User> userList=new ArrayList<>();
		User user1=new User();
		user1.setId(1);
		user1.setName("user1");
		user1.setEmail("user1.gmail.com");
		user1.setAddress("hyd");
		
		User user2=new User();
		user2.setId(2);
		user2.setName("user2");
		user2.setEmail("user2.gmail.com");
		user2.setAddress("hyd");
		
		User user3=new User();
		user3.setId(3);
		user3.setName("user3");
		user3.setEmail("user3.gmail.com");
		user3.setAddress("hyd");
		
		User user4=new User();
		user4.setId(4);
		user4.setName("user4");
		user4.setEmail("user4.gmail.com");
		user4.setAddress("hyd");
		
		User user5=new User();
		user5.setId(5);
		user5.setName("user5");
		user5.setEmail("user5.gmail.com");
		user5.setAddress("hyd");
		
		userList.add(user1);
		userList.add(user2);
		userList.add(user3);
		userList.add(user4);
		userList.add(user5);
		
		return userList;
	}

}

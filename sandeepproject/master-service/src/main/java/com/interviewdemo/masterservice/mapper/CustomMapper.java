package com.interviewdemo.masterservice.mapper;

import java.util.*;

import org.springframework.stereotype.Service;

import com.interviewdemo.masterservice.response.OrderResponse;
import com.interviewdemo.masterservice.response.UserResponse;

@Service
public class CustomMapper {

	public static Map<Integer, List<OrderResponse>> mapUsersToOrders(List<UserResponse> users, List<OrderResponse> orders) {
        Map<Integer, List<OrderResponse>> userOrdersMap = new HashMap<>();
        
        Map<Integer, UserResponse> userMap = new HashMap<>();

        // Initialize lists for each user in the map
        for (UserResponse user : users) {
            userOrdersMap.put(user.getId(), new ArrayList<>());
            userMap.put(user.getId(), user);
        }
        
        for (UserResponse user : users) {
            userOrdersMap.put(user.getId(), new ArrayList<>());
        }

        // Populate the map with orders
        for (OrderResponse order : orders) {
            if (userOrdersMap.containsKey(order.getUserId())) {
            	order.setUserDetails(userMap.get(order.getUserId()));
                userOrdersMap.get(order.getUserId()).add(order);
            } else {
                // Handle cases where an order might exist for a user not in the users list
                System.out.println("Warning: Order " + order.getId() + " belongs to an unknown user ID: " + order.getUserId());
            }
        }
        
        
        return userOrdersMap;
    }
}

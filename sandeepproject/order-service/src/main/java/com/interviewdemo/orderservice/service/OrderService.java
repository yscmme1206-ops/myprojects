package com.interviewdemo.orderservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.interviewdemo.orderservice.entity.Order;
import com.interviewdemo.orderservice.repository.OrderRepo;
import com.interviewdemo.orderservice.response.OrderResponse;

@Service
public class OrderService {

	@Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ModelMapper mapper;

    public List<OrderResponse> getAllOrderDetails() {
        List<Order> orders = orderRepo.getAllOrderDetails();
          List<OrderResponse> usersResonseList= orders.stream().map(order ->mapper.map(order, OrderResponse.class)).collect(Collectors.toList());
        		  //users.stream().map(user -> modelMapper.map(user, UserResponse.class))
               // .collect(Collectors.toList());
        return usersResonseList;
    }


}

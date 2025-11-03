package com.interviewdemo.orderservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.interviewdemo.orderservice.response.OrderResponse;
import com.interviewdemo.orderservice.service.OrderService;

@RestController
public class OrderController {

	@Autowired
    private OrderService orderService;

    @GetMapping("/orders")
    private ResponseEntity<List<OrderResponse>> getOrderDetails() {
        List<OrderResponse> ordersList = orderService.getAllOrderDetails();
        return ResponseEntity.status(HttpStatus.OK).body(ordersList);
    }
}

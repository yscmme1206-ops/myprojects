package com.interviewdemo.masterservice.controller;


import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.interviewdemo.masterservice.mapper.CustomMapper;
import com.interviewdemo.masterservice.response.OrderResponse;
import com.interviewdemo.masterservice.response.UserResponse;
import com.interviewdemo.masterservice.service.MasterService;

@RestController
public class MasterController {
	
	@Autowired
    private MasterService masterService;
	
	@Autowired
	private CustomMapper customMapper;
    
    @GetMapping("/fetchData")
    private ResponseEntity<Map<Integer, List<OrderResponse>>> getUserswithProductDetails() throws InterruptedException, ExecutionException {
    	
    	CompletableFuture<List<UserResponse>> userdetailsList = masterService.getUserDetails();
    	
    	CompletableFuture<List<OrderResponse>> orderdetailsList = masterService.getOrderDetails();
    	
    	CompletableFuture<Void> mergedList = CompletableFuture.allOf(userdetailsList,orderdetailsList);
    	
    	mergedList.get();
    	
    	List<UserResponse> userResults=userdetailsList.get();
    	
    	List<OrderResponse> orderResults=orderdetailsList.get(); 
    	
    	Map<Integer, List<OrderResponse>> combinedResults=customMapper.mapUsersToOrders(userResults, orderResults);
    	
    	
    	
    	 return ResponseEntity.status(HttpStatus.OK).body(combinedResults);
    }
    

}

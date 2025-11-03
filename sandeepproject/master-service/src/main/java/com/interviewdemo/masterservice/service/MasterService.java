package com.interviewdemo.masterservice.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.interviewdemo.masterservice.response.OrderResponse;
import com.interviewdemo.masterservice.response.UserResponse;;
@Service
public class MasterService {
	
	private final WebClient userClient;
	
	private final WebClient orderClient;
	
	public MasterService(WebClient.Builder webClientBuilder) {
		userClient=webClientBuilder.baseUrl("http://localhost:8081").build();
		orderClient=webClientBuilder.baseUrl("http://localhost:8082").build();
	}
	
	@Async("asyncExecutor")
	  public CompletableFuture<List<UserResponse>> getUserDetails() {
	    
	    return userClient.get().uri("/users").retrieve().bodyToMono(new ParameterizedTypeReference<List<UserResponse>>() {}).toFuture();
	  }
	
	@Async("asyncExecutor")
	  public CompletableFuture<List<OrderResponse>> getOrderDetails() {
	    
	    return orderClient.get().uri("/orders").retrieve().bodyToMono(new ParameterizedTypeReference<List<OrderResponse>>() {}).toFuture();
	  }

	  
	
}

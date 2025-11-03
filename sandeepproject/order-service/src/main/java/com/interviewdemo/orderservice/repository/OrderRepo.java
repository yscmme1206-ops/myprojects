package com.interviewdemo.orderservice.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.interviewdemo.orderservice.entity.Order;

@Repository
public class OrderRepo {
public List<Order> getAllOrderDetails() {
		
		List<Order> productList=new ArrayList<>();
		Order product1=new Order();
		product1.setId(1);
		product1.setProductName("product1");
		product1.setUserId(1);
		
		
		Order product2=new Order();
		product2.setId(2);
		product2.setProductName("product2");
		product2.setUserId(3);
		
		Order product3=new Order();
		product3.setId(3);
		product3.setProductName("product3");
		product3.setUserId(5);
		
		Order product4=new Order();
		product4.setId(4);
		product4.setProductName("product4");
		product4.setUserId(2);
		
		Order product5=new Order();
		product5.setId(5);
		product5.setProductName("product5");
		product5.setUserId(4);
		
		Order product6=new Order();
		product6.setId(6);
		product6.setProductName("product6");
		product6.setUserId(2);
		
		Order product7=new Order();
		product7.setId(7);
		product7.setProductName("product7");
		product7.setUserId(1);
		
		Order product8=new Order();
		product8.setId(8);
		product8.setProductName("product8");
		product8.setUserId(2);
		
		
		productList.add(product1);
		productList.add(product2);
		productList.add(product3);
		productList.add(product4);
		productList.add(product5);
		productList.add(product6);
		productList.add(product7);
		productList.add(product8);
		
		return productList;
	}
}

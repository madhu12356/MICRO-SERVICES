package com.ourfoods.service.impl;


import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ourfoods.builder.OrderBuilder;
import com.ourfoods.builder.OrderDTOBuilder;
import com.ourfoods.dao.OrderRepository;
import com.ourfoods.dto.OrderRequestDto;
import com.ourfoods.dto.OrderResponseDto;
import com.ourfoods.models.Order;
import com.ourfoods.service.OrderService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class OrderServiceImpl implements OrderService {
    
    private final OrderRepository orderRepository;
    
    private final RestTemplate restTemplate;
    
    public OrderServiceImpl(OrderRepository orderRepository, RestTemplate restTemplate) {
		this.orderRepository = orderRepository;
		this.restTemplate = restTemplate;
	}

	@Override
    public OrderResponseDto placeOrder(OrderRequestDto orderRequest) {
		
        Order order = OrderBuilder.buildOrderFromOrderDTO(orderRequest);
        
        Order savedOrder = orderRepository.save(order);
        
        OrderResponseDto orderResponseDto = OrderDTOBuilder.buildOrderRespDTOFromOrder(savedOrder);
    	String restaurantName = fetchRestaurantName(order);
    	orderResponseDto.setRestaurantName(restaurantName);
    	return orderResponseDto;
    }

	@Override
	public OrderResponseDto updateOrderStatus(long orderId, String status) {
		
		Order order = orderRepository.findById(orderId)
						.orElseThrow(() -> new IllegalArgumentException("Order Not Found with Id : "+orderId));
		order.setStatus(status);
		
		
		orderRepository.save(order);
		
		OrderResponseDto orderResponseDto = OrderDTOBuilder.buildOrderRespDTOFromOrder(order);
	    String restaurantName = fetchRestaurantName(order);
	    orderResponseDto.setRestaurantName(restaurantName);
		return orderResponseDto;
	}
	
	private String fetchRestaurantName(Order order) {
		String restaurantName = restTemplate.getForObject("http://RestaurantManagement/restaurants/name/"+order.getRestaurantId(), String.class);
		return restaurantName;
	}

	@Override
	@CircuitBreaker(name= "restaurantManagementCB", fallbackMethod = "fallBackForRestaurantName")
	public String getRestaurantName(long restaurantId) {
		return restTemplate.getForObject("http://RestaurantManagement/restaurants/name/"+restaurantId, String.class);

	}
	
	public String fallBackForRestaurantName(long restaurantId , Throwable throwable) {
		return " restaurant service is down";
	}
}
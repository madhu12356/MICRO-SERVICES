
package com.ourfoods.service;


import com.ourfoods.dto.OrderRequestDto;
import com.ourfoods.dto.OrderResponseDto;

public interface OrderService {
    
	OrderResponseDto placeOrder(OrderRequestDto orderRequest);
	
	OrderResponseDto updateOrderStatus(long orderId, String status);

	String getRestaurantName(long restaurantId);
	
	
}

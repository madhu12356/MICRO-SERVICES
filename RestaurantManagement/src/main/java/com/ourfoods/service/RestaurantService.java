package com.ourfoods.service;

import org.springframework.http.ResponseEntity;

import com.ourfoods.dto.OrderRequestDto;
import com.ourfoods.dto.OrderResponseDto;
import com.ourfoods.dto.RestaurantCreationResponse;
import com.ourfoods.dto.RestaurantRequestDto;
import com.ourfoods.dto.RestaurantResponseDto;

public interface RestaurantService {

	RestaurantCreationResponse addRestaurant(RestaurantRequestDto restaurantRequestDto) ;
	
	RestaurantResponseDto getRestaurentById(long retaurantId);

	ResponseEntity<OrderResponseDto> placeOrder(OrderRequestDto orderRequestDTO);
	

	
}

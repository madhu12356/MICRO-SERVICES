package com.ourfoods.service.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ourfoods.builder.RestaurantBuilder;
import com.ourfoods.builder.RestaurantDTOBuilder;
import com.ourfoods.dao.RestaurantRepository;
import com.ourfoods.dto.OrderRequestDto;
import com.ourfoods.dto.OrderResponseDto;
import com.ourfoods.dto.RestaurantCreationResponse;
import com.ourfoods.dto.RestaurantRequestDto;
import com.ourfoods.dto.RestaurantResponseDto;
import com.ourfoods.models.Restaurant;
import com.ourfoods.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {
	
	private final RestaurantRepository restaurantRepository;
	
	private final RestTemplate restTemplate;
  
	

	public RestaurantServiceImpl(RestaurantRepository restaurantRepository, RestTemplate restTemplate) {
		super();
		this.restaurantRepository = restaurantRepository;
		this.restTemplate = restTemplate;
	}

	@Override
	public RestaurantCreationResponse addRestaurant(RestaurantRequestDto restaurantRequestDto) {
		Restaurant restaurant = RestaurantBuilder.buildRestaurantFromRestaurantDTO(restaurantRequestDto);
		
		Restaurant savedRestaurant = restaurantRepository.save(restaurant);
		return new RestaurantCreationResponse(savedRestaurant.getRestaurantId() , savedRestaurant.getRestaurantName());
		
	}

	@Override
	public RestaurantResponseDto getRestaurentById(long restaurantId) {
		
		
		Restaurant restaurant = restaurantRepository.findById(restaurantId)
		                                   .orElseThrow(()-> new IllegalArgumentException("No restaurant found with id"+restaurantId));
		return RestaurantDTOBuilder.buildRestaurantRespDTOFromRestaurant(restaurant);
	}

	@Override
	public ResponseEntity<OrderResponseDto> placeOrder(OrderRequestDto orderRequestDTO) {
	   return restTemplate.postForEntity("http://localhost:8004/orders/placeorder", orderRequestDTO, OrderResponseDto.class);
		
	}
    
}

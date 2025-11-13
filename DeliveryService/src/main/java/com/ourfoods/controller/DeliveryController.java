package com.ourfoods.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ourfoods.client.RestaurantClient;
import com.ourfoods.dto.OrderResponseDto;
import com.ourfoods.dto.RestaurantCreationResponse;
import com.ourfoods.dto.RestaurantRequestDto;
import com.ourfoods.service.impl.DeliveryServiceImpl;



@RestController
@RequestMapping("/delivery")
public class DeliveryController {
	
	private final DeliveryServiceImpl deliveryService;
	
	
	public DeliveryController(DeliveryServiceImpl deliveryService) {
		super();
		this.deliveryService = deliveryService;
	}

	@PutMapping("/orderstatus/{orderId}")
	public ResponseEntity<OrderResponseDto> updateOrderStatus(@PathVariable(name = "orderId") long orderId ,@RequestParam(name="status") String status){
	 return deliveryService.updateOrderStatus(orderId, status);
		
	}
	
	@GetMapping("/restaurant-Name/{restaurntId}")
	public ResponseEntity<String> getRestaurantName(@PathVariable(name="restaurantId") long restaurantId) {
		return deliveryService.getRestaurantName(restaurantId);
		
	}
	
	@PostMapping("/add-restaurant")
	public ResponseEntity<RestaurantCreationResponse> addRestaurant(@RequestBody RestaurantRequestDto restaurantRequestDto){
		return deliveryService.addRestaurant(restaurantRequestDto);
	}

}
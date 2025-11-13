package com.ourfoods.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ourfoods.dto.OrderRequestDto;
import com.ourfoods.dto.OrderResponseDto;
import com.ourfoods.dto.RestaurantCreationResponse;
import com.ourfoods.dto.RestaurantRequestDto;
import com.ourfoods.dto.RestaurantResponseDto;
import com.ourfoods.service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
	
	
	public final RestaurantService restaurantService;
	
	@Value("${discount.food}")
	private int discount;
	
	private final Environment environment;
	
	
	
	public RestaurantController(RestaurantService restaurantService, Environment environment) {
		super();
		this.restaurantService = restaurantService;
		this.environment = environment;
	}
	
	@GetMapping("/discount")
	public int discount() {
		return discount;
	}


	@PostMapping("/add")
	public ResponseEntity<RestaurantCreationResponse> addRestaurant(@RequestBody RestaurantRequestDto restaurantRequestDto) {
		RestaurantCreationResponse restaurantCreationResponse = restaurantService.addRestaurant(restaurantRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(restaurantCreationResponse);
		
	}
	
	@GetMapping("/{restaurantId}")
	public ResponseEntity<RestaurantResponseDto> getRestaurentById(@PathVariable(name = "restaurantId") long restaurantId){
		RestaurantResponseDto restaurantResponseDto = restaurantService.getRestaurentById(restaurantId);
		return ResponseEntity.ok(restaurantResponseDto);
		
	}
  

	@GetMapping("/name/{restaurantId}")
	public ResponseEntity<String> getRestaurentNameById(@PathVariable(name = "restaurantId") long restaurantId){
		RestaurantResponseDto restaurantResponseDto = restaurantService.getRestaurentById(restaurantId);
		String port = environment.getProperty("local.server.port");
		return ResponseEntity.ok(restaurantResponseDto.getRestaurantName()+port);
		
	}
	
	@PostMapping("/order")
	public ResponseEntity<OrderResponseDto> placeOrder(@RequestBody OrderRequestDto  orderRequestDTO){
		return restaurantService.placeOrder(orderRequestDTO);
		
	}
}

package com.ourfoods.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ourfoods.dao.RestaurantRepository;
import com.ourfoods.dto.AddressRequestDto;
import com.ourfoods.dto.ItemRequestDto;
import com.ourfoods.dto.RestaurantCreationResponse;
import com.ourfoods.dto.RestaurantRequestDto;
import com.ourfoods.dto.RestaurantResponseDto;
import com.ourfoods.models.Address;
import com.ourfoods.models.Item;
import com.ourfoods.models.Restaurant;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals; 

@ExtendWith(MockitoExtension.class)
public class RestaurantServiceImplTest1{
	
	
	   @Mock
	   RestaurantRepository repository;
	   
	   
	   RestaurantServiceImpl restaurantServiceImpl;
	   
	  @BeforeEach
	   public void setup() {
		   
		   restaurantServiceImpl = new RestaurantServiceImpl(repository, null);
		   System.out.println("setup");
	   }
	
		@Test
		public void addRestaurantSuccess() {
			
			AddressRequestDto  addressRequestDto =  new AddressRequestDto();
			
			addressRequestDto.setState("Telangana");
			addressRequestDto.setCity("hyd");
			addressRequestDto.setPincode("533244");
			addressRequestDto.setLandMark("nanakramguda");
			
			ItemRequestDto itemRequestDto = new ItemRequestDto();
			
			itemRequestDto.setItemCategory("Biyanis");
			itemRequestDto.setItemName("chicken-biyani");
	
			
			List<ItemRequestDto> items = new ArrayList<>();
			
			items.add(itemRequestDto);
			
			RestaurantRequestDto restaurantRequestDto = new RestaurantRequestDto();
			
			restaurantRequestDto.setAddressRequestDto(addressRequestDto);
			restaurantRequestDto.setItemRequestDtoList(items);
			restaurantRequestDto.setRestaurantName("tindama");
			
			Restaurant restaurant = new Restaurant();
			restaurant.setRestaurantName("tindama");
			
			when(repository.save(any(Restaurant.class))).thenReturn(restaurant);
		
			
			RestaurantCreationResponse restaurantCreationResponse = restaurantServiceImpl.addRestaurant(restaurantRequestDto);
			
			assertNotNull(restaurantCreationResponse);
			assertEquals("tindama", restaurantCreationResponse.getRestaurantName());
			
		}
		@Test
		public void testGetRestaurantByIdSuccess() {

			Address address = new Address();
			
			address.setAddressId(1L);
			address.setCity("Hyderabad");
			
			Item item = new Item();
			item.setItemAvailable(true);
			item.setItemCategory("Biryanis");
			
			List<Item> items = new ArrayList<>();
			items.add(item);
			
			Restaurant restaurant = new Restaurant();
			restaurant.setRestaurantId(1L);
			restaurant.setRestaurantName("tindama");
			
			restaurant.setAddress(address);
			restaurant.setItems(items);
			 
			when(repository.findById(1L)).thenReturn(Optional.of(restaurant));
			
			RestaurantResponseDto RestaurantResponseDto = restaurantServiceImpl.getRestaurentById(1);
			
			assertNotNull(RestaurantResponseDto);
			assertEquals(1L, RestaurantResponseDto.getRestaurantId());
			assertEquals("tindama", RestaurantResponseDto.getRestaurantName());
	    }
		

}

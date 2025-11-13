package com.ourfoods.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

import com.ourfoods.dto.AddressResponseDto;
import com.ourfoods.dto.ItemResponseDto;
import com.ourfoods.dto.RestaurantResponseDto;
import com.ourfoods.models.Address;
import com.ourfoods.models.Item;
import com.ourfoods.models.Restaurant;

public class RestaurantDTOBuilder {

public static RestaurantResponseDto buildRestaurantRespDTOFromRestaurant(Restaurant restaurant) {
		
		return RestaurantResponseDto.builder()
						.restaurantId(restaurant.getRestaurantId())
						.restaurantName(restaurant.getRestaurantName())
						.rating(restaurant.getRating())
						.phoneNum(restaurant.getPhoneNum())
						.addressResponseDto(buildAddressRespDTO(restaurant.getAddress()))
						.itemResponseDtoList(buildItemRespDTOList(restaurant.getItems()))
						.build();
	}
	
	private static AddressResponseDto buildAddressRespDTO(Address address) {
		AddressResponseDto addressResponseDto = new AddressResponseDto();
		BeanUtils.copyProperties(address, addressResponseDto);
		return addressResponseDto;
	}
	
	private static List<ItemResponseDto> buildItemRespDTOList(List<Item> items){
		
		List<ItemResponseDto> itemResponseDtoList = new ArrayList<>(); 
		for(Item item : items) {
			ItemResponseDto itemResponseDto = new ItemResponseDto();
			BeanUtils.copyProperties(item, itemResponseDto);
			itemResponseDtoList.add(itemResponseDto);
		}
		return itemResponseDtoList;
	}

}

package com.ourfoods.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;

import com.ourfoods.dto.AddressRequestDto;
import com.ourfoods.dto.ItemRequestDto;
import com.ourfoods.dto.RestaurantRequestDto;
import com.ourfoods.models.Address;
import com.ourfoods.models.Item;
import com.ourfoods.models.Restaurant;


public class RestaurantBuilder {
	
	public static Restaurant buildRestaurantFromRestaurantDTO(RestaurantRequestDto restaurantRequestDto) {
		return Restaurant.builder()
					.restaurantName(restaurantRequestDto.getRestaurantName())
					.phoneNum(restaurantRequestDto.getPhoneNum())
					.address(buildAddressFromAddressDTO(restaurantRequestDto.getAddressRequestDto()))
					.items(buildItemsFromItemsDTO(restaurantRequestDto.getItemRequestDtoList()))
					.build();
	}
	
	private static Address buildAddressFromAddressDTO(AddressRequestDto addressRequestDto) {
		Address address = new Address();
		BeanUtils.copyProperties(addressRequestDto, address);
		return address;
	}
	
	private static List<Item> buildItemsFromItemsDTO(List<ItemRequestDto> itemRequestDtos){
		List<Item> items = new ArrayList<Item>();
		
		for(ItemRequestDto itemRequestDto : itemRequestDtos) {
			Item item = new Item();
			BeanUtils.copyProperties(itemRequestDto, item);
			items.add(item);
			
		}	
		return items;
	}

}

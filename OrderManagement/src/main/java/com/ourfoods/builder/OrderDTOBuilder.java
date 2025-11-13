package com.ourfoods.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;


import com.ourfoods.dto.OrderItemResponseDto;
import com.ourfoods.dto.OrderResponseDto;
import com.ourfoods.models.Order;
import com.ourfoods.models.OrderItem;



public class OrderDTOBuilder {
	

	public static OrderResponseDto buildOrderRespDTOFromOrder(Order order) {
		OrderDTOBuilder orderDTOBuilder = new OrderDTOBuilder();
		return OrderResponseDto.builder()
			.orderId(order.getOrderId())
			.status(order.getStatus())
			.orderPrice(order.getOrderPrice())
			.orderItems(buildOrderItemResponseDtos(order.getOrderItems()))
			.build();
				
	}
	
	private static List<OrderItemResponseDto> buildOrderItemResponseDtos(List<OrderItem> orderItems){
		List<OrderItemResponseDto> orderItemResponseDtoList = new ArrayList<>();
		
		for(OrderItem orderItem : orderItems) {
			OrderItemResponseDto orderItemResponseDto = new OrderItemResponseDto();
			BeanUtils.copyProperties(orderItem, orderItemResponseDto);
			orderItemResponseDtoList.add(orderItemResponseDto);
		}
		return orderItemResponseDtoList;
	}

}
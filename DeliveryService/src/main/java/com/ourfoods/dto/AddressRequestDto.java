package com.ourfoods.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                                
@NoArgsConstructor
@AllArgsConstructor
public class AddressRequestDto {
	
	
	private String landMark;
	
	private String city;
	
	private String pincode;
	
	private String state;

}

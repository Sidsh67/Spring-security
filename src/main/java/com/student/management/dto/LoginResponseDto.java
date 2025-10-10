package com.student.management.dto;

import lombok.Data;

@Data
public class LoginResponseDto {

	String jwt;
	long userId;
	
}

package com.student.management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.dto.LoginRequestDto;
import com.student.management.dto.LoginResponseDto;
import com.student.management.security.CustomUserDetailService;
import com.student.management.service.AuthService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private AuthService authservice;
	
	
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginReqDto){
		
		return ResponseEntity.ok(authservice.login(loginReqDto));
	}
	
	
}

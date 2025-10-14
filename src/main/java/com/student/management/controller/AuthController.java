package com.student.management.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.management.dto.LoginRequestDto;
import com.student.management.dto.LoginResponseDto;
import com.student.management.dto.SignUpResponseDto;
import com.student.management.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authservice;
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginReqDto){
		
		return ResponseEntity.ok(authservice.login(loginReqDto));
	}
	
	@PostMapping("/signup")
	public ResponseEntity<SignUpResponseDto> signup(@RequestBody LoginRequestDto signUpRequestDto){
		
		return ResponseEntity.ok(authservice.signUp(signUpRequestDto));
	}
	
	
}

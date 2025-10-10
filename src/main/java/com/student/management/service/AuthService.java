package com.student.management.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.student.management.dto.LoginRequestDto;
import com.student.management.dto.LoginResponseDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final AuthenticationManager authenticationManager;
	
	public LoginResponseDto login(LoginRequestDto loginReqDto) {
		Authentication authentication= authenticationManager.authenticate(loginReqDto.getUsename(),loginReqDto.getPassword());
		return null;
	}

	
}

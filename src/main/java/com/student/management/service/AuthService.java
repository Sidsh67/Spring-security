package com.student.management.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.student.management.dto.LoginRequestDto;
import com.student.management.dto.LoginResponseDto;
import com.student.management.dto.SignUpResponseDto;
import com.student.management.model.Users;
import com.student.management.repo.UserRepository;
import com.student.management.security.AuthUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final AuthenticationManager authenticationManager;
	private final AuthUtil authUtil;

	private final PasswordEncoder passwordEncode;
	private final UserRepository userRepo;
	
	
	public LoginResponseDto login(LoginRequestDto loginReqDto) {
		Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginReqDto.getUsername(), loginReqDto.getPassword()));
		Users user= (Users) authentication.getPrincipal();
		String token= authUtil.generateAccessToken(user);
		return new LoginResponseDto(token,user.getId());
	}

	public SignUpResponseDto signUp(LoginRequestDto signUpRequestDto) {
		userRepo.findByUsername(signUpRequestDto.getUsername()).ifPresent(user ->  new IllegalArgumentException("user already exist"));

	Users user= userRepo.save(Users.builder()
				.username(signUpRequestDto.getUsername())
				.password(passwordEncode.encode(signUpRequestDto.getPassword()))
				.build());
		
		return new SignUpResponseDto(user.getId(),user.getUsername());
	}

	
}

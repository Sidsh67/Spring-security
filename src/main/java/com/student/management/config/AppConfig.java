package com.student.management.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class AppConfig {

//	private final PasswordEncoder passwordEncoder;
	
	@Bean
	public PasswordEncoder passwordEncoder1() {
		
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		
		return configuration.getAuthenticationManager();
	}
	
	
//	@Bean
//	UserDetailsService userDetailService() {
//		
//		UserDetails user1=User.withUsername("student")
//				.password(passwordEncoder.encode("student"))
//				.roles("STUDENT")
//				.build();
//
//		UserDetails user2=User.withUsername("course")
//				.password(passwordEncoder.encode("course"))
//				.roles("COURSE")
//				.build();
//		
//		return new InMemoryUserDetailsManager(user1,user2);
//		
//	}
	
}

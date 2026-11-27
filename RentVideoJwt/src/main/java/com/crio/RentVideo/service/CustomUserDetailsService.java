package com.crio.RentVideo.service;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.crio.RentVideo.model.AppUser;
import com.crio.RentVideo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{

	private final UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		 AppUser appUser = userRepository.findByEmail(email)
	                .orElseThrow(() ->
	                        new UsernameNotFoundException("User not found"));

	        return User.builder()
	                .username(appUser.getEmail())
	                .password(appUser.getPassword())
	                .authorities(
	                        new SimpleGrantedAuthority(
	                                "ROLE_" + appUser.getRole().name()))
	                .build();
	}

}

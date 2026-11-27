package com.crio.RentVideo.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.crio.RentVideo.dto.AuthResponse;
import com.crio.RentVideo.dto.LoginRequest;
import com.crio.RentVideo.dto.RegisterRequest;
import com.crio.RentVideo.dto.UserResponse;
import com.crio.RentVideo.model.AppUser;
import com.crio.RentVideo.model.Role;
import com.crio.RentVideo.repository.*;
import com.crio.RentVideo.security.JwtService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

 
    @Transactional
    public UserResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "Email is already registered");
        }

        AppUser user = new AppUser();

        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());

        user.setRole(
                request.getRole() == null
                        ? Role.CUSTOMER
                        : request.getRole());

        AppUser savedUser = userRepository.save(user);

        return convertToResponse(savedUser);
    }

   
    public AuthResponse login(LoginRequest request) {

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword());

        authenticationManager.authenticate(authentication);

        AppUser user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow();

        String token = jwtService.generateToken(user);

        UserResponse userResponse =
                convertToResponse(user);

        return new AuthResponse(
                token,
                "Bearer",
                userResponse);
    }

    
    private UserResponse convertToResponse(AppUser user) {

        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole());
    }
	
}

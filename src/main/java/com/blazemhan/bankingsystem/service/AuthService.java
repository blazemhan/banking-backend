package com.blazemhan.bankingsystem.service;

import com.blazemhan.bankingsystem.customs.AppUserDetails;
import com.blazemhan.bankingsystem.dto.*;
import com.blazemhan.bankingsystem.entity.User;
import com.blazemhan.bankingsystem.enums.Role;
import com.blazemhan.bankingsystem.exception.InvalidCredentialsException;
import com.blazemhan.bankingsystem.exception.ResourceNotFoundException;
import com.blazemhan.bankingsystem.jwts.JwtUtils;
import com.blazemhan.bankingsystem.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuthService {

        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtUtils jwtUtils) {
            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
    }


    @Transactional
        public UserResponse register(RegisterRequest request) {
            if(userRepository.findByEmail(request.getEmail()).isPresent()) {
                throw new IllegalStateException("Email already exists");
            }

            User user = new User();
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setFirstName(request.getFirstName());
            user.setLastName(request.getLastName());
            user.setRole(Role.CUSTOMER);
            userRepository.save(user);

            return new UserResponse("User registered successfully", LocalDateTime.now());
        }

        public LoginResponse login(LoginRequest request) {

            try{
                String token = null;
                User user = null;
                Authentication authentication =authenticationManager.authenticate(new
                        UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
                if(authentication.isAuthenticated()){
                    AppUserDetails userDetails = (AppUserDetails) authentication.getPrincipal();
                    assert userDetails != null;
                   user=  userDetails.getUser();

                    token = jwtUtils.generateToken(user);
                }
                assert user != null;
                return new LoginResponse(token, new UserDto(user));
                }

            catch (BadCredentialsException ex){
                throw new InvalidCredentialsException("Authentication Failed:  Password or Email is Incorrect");

            }
        }
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserDto::new)
                .toList();
    }



}


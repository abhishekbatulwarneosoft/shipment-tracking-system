package com.company.shipment.service;

import com.company.shipment.auth.dto.AuthResponse;
import com.company.shipment.auth.dto.LoginRequest;
import com.company.shipment.auth.dto.RegisterRequest;
import com.company.shipment.common.enums.Role;
import com.company.shipment.exception.DuplicateResourceException;
import com.company.shipment.exception.InvalidCredentialsException;
import com.company.shipment.repository.UserRepository;
import com.company.shipment.security.JwtService;
import com.company.shipment.security.PasswordService;
import com.company.shipment.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class AuthService {


    private final UserRepository userRepository;

    private final PasswordService passwordService;

    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordService passwordService,
                       JwtService jwtService){
        this.userRepository = userRepository;
        this.passwordService = passwordService;
        this.jwtService = jwtService;
    }

    public void register(RegisterRequest request){

        if (userRepository.existsByUsername(request.getUsername())){
            throw new DuplicateResourceException("Username Already exists");
        }

        Role role;

        try {

            role = Role.valueOf(request.getRole().toUpperCase());
        } catch (IllegalArgumentException ex){

            throw new IllegalArgumentException("Invalid role");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordService.encode(request.getPassword()))
                .role(role.name())
                .build();

        userRepository.save(user);


    }

    public AuthResponse login(LoginRequest request){

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        boolean passwordMatches = passwordService.matches(request.getPassword(), user.getPassword());

        if(!passwordMatches){

            throw new InvalidCredentialsException("Invalid username or password");
        }

        String token = jwtService.generateToken(user.getUsername(),user.getRole());

        return AuthResponse.builder()
                .token(token)
                .username(user.getUsername())
                .role(user.getRole())
                .build();
    }
}

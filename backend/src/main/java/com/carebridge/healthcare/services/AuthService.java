package com.carebridge.healthcare.services;

import com.carebridge.healthcare.config.JwtTokenProvider;
import com.carebridge.healthcare.dto.LoginRequestDTO;
import com.carebridge.healthcare.dto.LoginResponseDTO;
import com.carebridge.healthcare.dto.UserDTO;
import com.carebridge.healthcare.entities.User;
import com.carebridge.healthcare.exceptions.UnauthorizedException;
import com.carebridge.healthcare.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public LoginResponseDTO login(LoginRequestDTO loginRequest) {
        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new UnauthorizedException("Invalid username or password"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid username or password");
        }

        if (!user.getActive()) {
            throw new UnauthorizedException("User account is inactive");
        }

        String token = jwtTokenProvider.generateToken(user.getUsername());
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getUsername());

        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        UserDTO userDTO = mapToDTO(user);

        return LoginResponseDTO.builder()
                .token(token)
                .refreshToken(refreshToken)
                .user(userDTO)
                .build();
    }

    public LoginResponseDTO refreshToken(String refreshToken) {
        if (!jwtTokenProvider.validateToken(refreshToken)) {
            throw new UnauthorizedException("Invalid or expired refresh token");
        }

        String username = jwtTokenProvider.getUsernameFromToken(refreshToken);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UnauthorizedException("User not found"));

        String newToken = jwtTokenProvider.generateToken(username);
        String newRefreshToken = jwtTokenProvider.generateRefreshToken(username);

        UserDTO userDTO = mapToDTO(user);

        return LoginResponseDTO.builder()
                .token(newToken)
                .refreshToken(newRefreshToken)
                .user(userDTO)
                .build();
    }

    private UserDTO mapToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .phoneNumber(user.getPhoneNumber())
                .role(user.getRole())
                .active(user.getActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}

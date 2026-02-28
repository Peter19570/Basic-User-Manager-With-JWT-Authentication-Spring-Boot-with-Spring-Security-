package com.example.auth.service;

import com.example.auth.dto.request.LoginRequestDto;
import com.example.auth.dto.request.RegisterRequestDto;
import com.example.auth.dto.response.AuthResponseDto;
import com.example.auth.mapper.UserMapper;
import com.example.auth.model.User;
import com.example.auth.repo.UserRepo;
import com.example.auth.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepo userRepo;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public AuthResponseDto register(RegisterRequestDto dto){
        if (userRepo.existsByEmail(dto.email())){
            throw new RuntimeException("Email already taken");
        }
        if (!Objects.equals(dto.password(), dto.confirmPassword())){
            throw new RuntimeException("Password don't match");
        }
        User user = userMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.password()));
        User savedUser = userRepo.save(user);

        return generateToken((UserDetails) savedUser);
    }

    public AuthResponseDto login(LoginRequestDto dto){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.email(), dto.password()));
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return generateToken(userDetails);
    }

    private AuthResponseDto generateToken(UserDetails userDetails){
        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);
        return new AuthResponseDto(accessToken, refreshToken);
    }


}

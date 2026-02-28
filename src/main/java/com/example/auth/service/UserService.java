package com.example.auth.service;

import com.example.auth.dto.request.UserUpdateRequestDto;
import com.example.auth.dto.response.UserResponseDto;
import com.example.auth.mapper.UserMapper;
import com.example.auth.model.User;
import com.example.auth.repo.UserRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final UserMapper userMapper;

    public UserResponseDto getUser(String email){
        User user = userRepo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User notfound"));
        return userMapper.toDto(user);
    }

    public List<UserResponseDto> getAllUsers(){
        List<User> users = userRepo.findAll();
        return userMapper.toDtos(users);
    }

    @Transactional
    public UserResponseDto updateUser(Long id, UserUpdateRequestDto dto){
        User user = userRepo.findById(id).orElseThrow(()->new UsernameNotFoundException("User does not exist"));
        userMapper.toEntityFromDto(dto, user);
        return userMapper.toDto(user);
    }

    public void deleteUser(Long id){
        userRepo.deleteById(id);
    }
}

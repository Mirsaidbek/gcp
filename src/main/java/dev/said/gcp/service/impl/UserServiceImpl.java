package dev.said.gcp.service.impl;

import dev.said.gcp.dto.request.UserCreateRequestDto;
import dev.said.gcp.dto.response.UserResponseDto;
import dev.said.gcp.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        return null;
    }

    @Override
    public UserResponseDto createUser(UserCreateRequestDto request) {


            return null;
    }

    @Override
    public UserResponseDto getUserById(String id) {
        return null;
    }

    @Override
    public UserResponseDto getUserByPinfl(String pinfl) {
        return null;
    }
}

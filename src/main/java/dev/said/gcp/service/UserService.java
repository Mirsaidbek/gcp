package dev.said.gcp.service;

import dev.said.gcp.dto.request.UserCreateRequestDto;
import dev.said.gcp.dto.response.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    Page<UserResponseDto> getAllUsers(Pageable pageable);

    UserResponseDto createUser(UserCreateRequestDto request);

    UserResponseDto getUserById(Long id);

    UserResponseDto getUserByPinfl(String pinfl);

    String testNotificationServiceAdapter(String word);
}

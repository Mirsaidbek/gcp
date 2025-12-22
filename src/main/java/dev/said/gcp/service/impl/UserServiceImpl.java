package dev.said.gcp.service.impl;

import dev.said.gcp.component.adapter.NotificationServiceAdapter;
import dev.said.gcp.dto.request.UserCreateRequestDto;
import dev.said.gcp.dto.response.UserResponseDto;
import dev.said.gcp.entity.BaseEntity;
import dev.said.gcp.entity.User;
import dev.said.gcp.exception.UserNotFoundException;
import dev.said.gcp.mapper.UserMapper;
import dev.said.gcp.repository.UserRepository;
import dev.said.gcp.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final NotificationServiceAdapter notificationServiceAdapter;

    @Override
    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        log.info("getAllUsers ");
        return userRepository.findAll(pageable).map(userMapper::toDto);
    }

    @Override
    public UserResponseDto createUser(UserCreateRequestDto request) {
        log.info("createUser request: {}", request.toString());

        User newUser = userMapper.toEntity(request);

        newUser = userRepository.save(newUser);

        log.info("createUser  created user: {}", newUser.toString());

        return userMapper.toDto(newUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id.toString()));
        log.info("getUserById: {}-> {}", id, user.toString());

        return userRepository
            .findById(id)
            .filter(BaseEntity::isActive)
            .map(userMapper::toDto)
            .orElseThrow(() -> new UserNotFoundException(id.toString()));
    }

    @Override
    public UserResponseDto getUserByPinfl(String pinfl) {
        User user = userRepository.findByPinfl(pinfl).orElseThrow(() -> new UserNotFoundException(pinfl));
        log.info("getUserByPinfl: {}->  {}", pinfl, user.toString());

        return userRepository
            .findByPinfl(pinfl)
            .filter(BaseEntity::isActive)
            .map(userMapper::toDto)
            .orElseThrow(() -> new UserNotFoundException(pinfl));

    }

    @Override
    public String testNotificationServiceAdapter(String word) {
        String requestTestGet = notificationServiceAdapter.requestTestGet(word);
        return "Result: " + requestTestGet + "NotificationServiceAdapter was tested";

    }
}

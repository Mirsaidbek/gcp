package dev.said.gcp.controller;

import dev.said.gcp.dto.request.UserCreateRequestDto;
import dev.said.gcp.dto.response.UserResponseDto;
import dev.said.gcp.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/gcp/users")
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class UserController {
    final UserService userService;

    @GetMapping
    public ResponseEntity<Page<UserResponseDto>> getAllUsers(
        @PageableDefault(
            page = 0,
            size = 20,
            sort = "id",
            direction = Sort.Direction.ASC
        ) Pageable pageable
    ) {
        return ResponseEntity.ok(userService.getAllUsers(pageable));
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @NotNull @RequestBody UserCreateRequestDto request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    @GetMapping("/by-id/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@Positive @PathVariable("id") Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }


    @GetMapping("/by-pinfl/{pinfl}")
    public ResponseEntity<UserResponseDto> getUserByPinfl(@Positive @PathVariable("pinfl") String pinfl) {
        return ResponseEntity.ok(userService.getUserByPinfl(pinfl));
    }

    @GetMapping("/test-rest-client/{word}")
    public ResponseEntity<String> testNotificationServiceAdapter(@PathVariable("word") String word) {
        return ResponseEntity.ok(userService.testNotificationServiceAdapter(word));
    }


//    GET api/gcp/users
//    POST api/gcp/users
//    GET api/gcp/users/by-id/{id}
//    GET api/gcp/users/by-pinfl/{pinfl}

}

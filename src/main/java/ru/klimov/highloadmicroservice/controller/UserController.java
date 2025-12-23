package ru.klimov.highloadmicroservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.klimov.highloadmicroservice.dto.UserRequestDto;
import ru.klimov.highloadmicroservice.dto.UserResponseDto;
import ru.klimov.highloadmicroservice.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public Mono<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        return userService.createUser(userRequestDto);
    }

    @GetMapping
    public Flux<UserResponseDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public Mono<UserResponseDto> getUserById(@PathVariable Long userId) {
        return userService.getUserById(userId);
    }

    @PutMapping("/{userId}")
    public Mono<UserResponseDto> updateUserById(@PathVariable Long userId,
                                                @Valid @RequestBody UserRequestDto userRequestDto) {

        return userService.updateUserById(userId, userRequestDto);
    }

    @DeleteMapping("/{userId}")
    public Mono<Void> deleteUserById(@PathVariable Long userId) {
        return userService.deleteUserById(userId);
    }
}


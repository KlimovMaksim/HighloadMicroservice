package ru.klimov.highloadmicroservice.service;

import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.reactor.ratelimiter.operator.RateLimiterOperator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ru.klimov.highloadmicroservice.dto.UserRequestDto;
import ru.klimov.highloadmicroservice.dto.UserResponseDto;
import ru.klimov.highloadmicroservice.mapper.UserMapper;
import ru.klimov.highloadmicroservice.repository.UserRepository;

import java.util.NoSuchElementException;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final RateLimiter rateLimiter;

    public Mono<UserResponseDto> createUser(UserRequestDto userRequestDto) {
        return Mono.just(userRequestDto)
                .map(userMapper::toUser)
                .flatMap(userRepository::save)
                .map(userMapper::toUserResponseDto)
                .transformDeferred(RateLimiterOperator.of(rateLimiter))
                .doOnSuccess(response -> log.info("Created user with ID: {}", response.getId()));
    }

    public Flux<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .map(userMapper::toUserResponseDto)
                .doOnComplete(() -> log.info("Get all users complete."));
    }

    public Mono<UserResponseDto> getUserById(Long userId) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new NoSuchElementException("User not found.")))
                .map(userMapper::toUserResponseDto)
                .doOnSuccess(response -> log.info("Get user with ID: {}", response.getId()));
    }

    public Mono<UserResponseDto> updateUserById(Long userId, UserRequestDto userRequestDto) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new NoSuchElementException("User not found.")))
                .map(existingUser -> userMapper.toUser(existingUser, userRequestDto))
                .flatMap(userRepository::save)
                .map(userMapper::toUserResponseDto)
                .transformDeferred(RateLimiterOperator.of(rateLimiter))
                .doOnSuccess(response -> log.info("Update user with ID: {}", response.getId()));
    }

    public Mono<Void> deleteUserById(Long userId) {
        return userRepository.findById(userId)
                .switchIfEmpty(Mono.error(new NoSuchElementException("User not found.")))
                .flatMap(userRepository::delete)
                .transformDeferred(RateLimiterOperator.of(rateLimiter))
                .doOnSuccess(unused -> log.info("Delete user with ID: {}", userId));
    }
}
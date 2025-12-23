package ru.klimov.highloadmicroservice.handler;

import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.reactive.result.method.annotation.ResponseEntityExceptionHandler;
import reactor.core.publisher.Mono;
import ru.klimov.highloadmicroservice.dto.ErrorResponseDto;

import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(NoSuchElementException.class)
    public Mono<ResponseEntity<ErrorResponseDto>> handleNoSuchElementException(Exception exception) {
        ErrorResponseDto errorResponseDto = ErrorResponseDto.builder()
                .message(exception.getMessage())
                .result(false)
                .build();

        return Mono.just(ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponseDto));
    }

    @ExceptionHandler(BindException.class)
    public Mono<ResponseEntity<ErrorResponseDto>> handleBindException(Exception ex) {
        ErrorResponseDto errorResponseDto = ErrorResponseDto.builder()
                .message(ex.getMessage())
                .result(false)
                .build();

        return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto));
    }

    @ExceptionHandler(RequestNotPermitted.class)
    public Mono<ResponseEntity<ErrorResponseDto>> handleRequestNotPermitted() {
        ErrorResponseDto errorResponseDto = ErrorResponseDto.builder()
                .message("Request not permitted.")
                .result(false)
                .build();

        return Mono.just(ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(errorResponseDto));
    }
}

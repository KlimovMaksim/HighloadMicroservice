package ru.klimov.highloadmicroservice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserRequestDto {

    @NotNull(message = "Name can't be empty.")
    private String name;

    @NotNull(message = "Email can't be empty.")
    private String email;

    @NotNull(message = "Password can't be empty.")
    private String password;
}

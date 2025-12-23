package ru.klimov.highloadmicroservice.dto;

import lombok.Data;

@Data
public class UserResponseDto {

    private long id;
    private String name;
    private String email;
}

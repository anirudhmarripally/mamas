package com.MAMA.Paylods;

public class EmployeeResponseDto {
    public String username;
    public String password;
    public String message;

    public EmployeeResponseDto(String username, String password, String message) {
        this.username = username;
        this.password = password;
        this.message = message;
    }
}


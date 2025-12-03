package com.example.Payment_Flux.dto;

import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String password;
    private String email;
    private Double initialBalance;
}

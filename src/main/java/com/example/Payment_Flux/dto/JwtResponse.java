package com.example.Payment_Flux.dto;

import lombok.Data;


@Data
public class JwtResponse {
    private String token;
    private Long id;
    private String username;

    public JwtResponse(String token, Long id, String username) {
        this.token = token;
        this.id = id;
        this.username = username;
    }
}

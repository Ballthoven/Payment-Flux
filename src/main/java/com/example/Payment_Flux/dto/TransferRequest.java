package com.example.Payment_Flux.dto;

import lombok.Data;

@Data
public class TransferRequest {
    private Long receiverId;
    private Double amount;
    private String currency;
}

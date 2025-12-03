package com.example.Payment_Flux.driver;

import com.example.Payment_Flux.dto.TransferRequest;
import com.example.Payment_Flux.model.Transaction;
import com.example.Payment_Flux.security.UserDetailsImplementation;
import com.example.Payment_Flux.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RequestMapping("/api/transaction")
@RestController
public class TransactionDriver {
    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> SendMoney(
            @AuthenticationPrincipal UserDetailsImplementation userDetailsImplementation,
            @RequestBody TransferRequest transferRequest
            )
    {
        Transaction transaction = transactionService.processTransfer(userDetailsImplementation.getId(), transferRequest);
        return ResponseEntity.ok(transaction);
    }
}

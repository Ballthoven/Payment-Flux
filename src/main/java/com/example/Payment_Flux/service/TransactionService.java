package com.example.Payment_Flux.service;

import com.example.Payment_Flux.dto.TransferRequest;
import com.example.Payment_Flux.exemption.InsufficientFundsException;
import com.example.Payment_Flux.model.Transaction;
import com.example.Payment_Flux.model.User;
import com.example.Payment_Flux.repository.TransactionRepository;
import com.example.Payment_Flux.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class TransactionService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private NoficationService noficationService;

    @Transactional
    public Transaction processTransfer(Long senderId, TransferRequest transferRequest) {

            User sender = userRepository.findById(senderId)
                    .orElseThrow(() -> new RuntimeException("Sender not found lmao"));

            User receiver = userRepository.findById(transferRequest.getReceiverId())
                    .orElseThrow(() -> new RuntimeException("Receiver not found lmao"));

            if(sender.getBalance() < transferRequest.getAmount()) {
                throw new InsufficientFundsException("Insufficient Funds! Go hustle make you see food chop lol");
            }

            sender.setBalance(sender.getBalance() - transferRequest.getAmount());
            receiver.setBalance(receiver.getBalance() + transferRequest.getAmount());

            userRepository.save(sender);
            userRepository.save(receiver);

            Transaction transaction = new Transaction();
            transaction.setSenderId(sender.getId());
            transaction.setReceiverId(receiver.getId());
            transaction.setAmount(transferRequest.getAmount());
            transaction.setCurrency(transferRequest.getCurrency());
            transaction.setTimestamp(LocalDateTime.now());
            transaction.setStatus("COMPLETED");

            Transaction savedTransaction = transactionRepository.save(transaction);

            noficationService.sendTransferNotification(sender.getEmail(), transferRequest.getAmount());

            return savedTransaction;

    }
}

package com.example.Payment_Flux.repository;


import com.example.Payment_Flux.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}

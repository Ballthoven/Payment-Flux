package com.example.Payment_Flux.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NoficationService {

    @Async
    public void sendTransferNotification(String email, Double amount) {
        try {
            //Two second delay on each tf
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}

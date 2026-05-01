package com.fraud.detection.transaction.controller;

import com.fraud.detection.common.model.Transaction;
import com.fraud.detection.transaction.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Transaction transaction) {
        transaction.setTimestamp(Instant.now());
        transactionService.process(transaction);
        return ResponseEntity.ok("Transaction sent!!");
    }


}

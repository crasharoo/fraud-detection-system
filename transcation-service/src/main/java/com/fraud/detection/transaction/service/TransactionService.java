package com.fraud.detection.transaction.service;

import com.fraud.detection.common.model.Transaction;
import com.fraud.detection.transaction.producer.TransactionProducer;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionProducer producer;

    public TransactionService(TransactionProducer producer) {
        this.producer = producer;
    }

    public void process(Transaction txn) {
        producer.sendTransaction(txn);
    }

}

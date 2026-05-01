package com.fraud.detection.fraud.consumer;

import com.fraud.detection.common.model.Transaction;
import com.fraud.detection.fraud.producer.FraudAlertProducer;
import com.fraud.detection.fraud.service.FraudDetectionService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TransactionConsumer {

    private final FraudDetectionService  fraudDetectionService;
    private final FraudAlertProducer producer;

    public TransactionConsumer(FraudDetectionService service, FraudAlertProducer producer) {
        this.fraudDetectionService = service;
        this.producer = producer;
    }

    // Listener to consume transactions produced by transaction-service
    @KafkaListener(topics = "transactions", groupId = "fraud-group")
    public void consume(Transaction txn) {
        System.out.println("Processing txn : " + txn.getTransactionId());
        if (txn.getAmount() == 99999) {
            throw new RuntimeException("Failure for testing...");
        }
        fraudDetectionService.detect(txn)
                .ifPresent(producer::sendAlerrt);
    }

}

package com.fraud.detection.fraud.consumer;

import com.fraud.detection.common.model.Transaction;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DlqConsumer {

    @KafkaListener(topics = "fraud-alerts-dlq", groupId = "dlq-group")
    public void consumeDlq(Transaction txn) {
        System.out.println("DLQ Message detected");
        System.out.println("Txn failed permanently : " + txn.getTransactionId());
    }

}

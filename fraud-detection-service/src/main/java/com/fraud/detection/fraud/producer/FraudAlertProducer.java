package com.fraud.detection.fraud.producer;

import com.fraud.detection.common.model.FraudAlert;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class FraudAlertProducer {

    private final KafkaTemplate<String, FraudAlert> kafkaTemplate;

    public FraudAlertProducer(KafkaTemplate<String, FraudAlert> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendAlerrt(FraudAlert alert) {
        kafkaTemplate.send("fraud-alerts", alert.getUserId(), alert);
    }

}

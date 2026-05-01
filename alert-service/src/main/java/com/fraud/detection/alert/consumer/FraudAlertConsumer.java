package com.fraud.detection.alert.consumer;


import com.fraud.detection.alert.service.AlertService;
import com.fraud.detection.common.model.FraudAlert;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class FraudAlertConsumer {

    private final AlertService alertService;

    public FraudAlertConsumer(AlertService alertService) {
        this.alertService = alertService;
    }

    @KafkaListener(topics = "fraud-alerts", groupId = "alert-group")
    public void consume(FraudAlert alert) {
        System.out.println("Received fraud alert for transaction: " + alert.getTransactionId());
        alertService.handleAlerts(alert);
    }

}

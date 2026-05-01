package com.fraud.detection.alert.service;

import com.fraud.detection.common.model.FraudAlert;
import org.springframework.stereotype.Service;

/**
 * Business logic for raising alerts if consumed from Kafka
 */
@Service
public class AlertService {

    public void handleAlerts(FraudAlert alert) {

        // business logic will go in here
        System.out.println("FRAUD ALERT!!");
        System.out.println("User: " + alert.getUserId());
        System.out.println("Transaction: " + alert.getTransactionId());
        System.out.println("Reason: " + alert.getReason());

        // whatever type of msg needs to be sent should be done here
        // sms, email etc.

    }

}

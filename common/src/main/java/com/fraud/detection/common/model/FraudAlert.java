package com.fraud.detection.common.model;

import lombok.Data;

import java.time.Instant;

@Data
public class FraudAlert {
    private String alertId;
    private String transactionId;
    private String userId;
    private FraudReason reason;
    private Instant createdAt;
}

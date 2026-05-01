package com.fraud.detection.common.model;


import lombok.Data;

import java.time.Instant;

@Data
public class Transaction {
    private String transactionId;
    private String userId;
    private double amount;
    private String location;
    private Instant timestamp;
}

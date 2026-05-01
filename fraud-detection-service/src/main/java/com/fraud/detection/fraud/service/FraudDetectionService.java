package com.fraud.detection.fraud.service;


import com.fraud.detection.common.model.FraudAlert;
import com.fraud.detection.common.model.FraudReason;
import com.fraud.detection.common.model.Transaction;
import com.fraud.detection.fraud.state.UserActivityStore;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Handles business logic for identifying fraudulent transactions
 */
@Service
public class FraudDetectionService {

    private static final int MAX_TXN = 3;
    private static final int TIME_WINDOW = 10; //in seconds

    private final UserActivityStore store;

    public FraudDetectionService(UserActivityStore store) {
        this.store = store;
    }

    public Optional<FraudAlert> detect(Transaction txn) {

        String userId = txn.getUserId();
        Instant now = txn.getTimestamp();

        List<Instant> recentTxns = store.getRecentTxns(userId);
        String lastLocation = store.getLastLocation(userId);

        // Rule 1. High freq
        long count = recentTxns.stream()
                .filter(t -> t.isAfter(now.minusSeconds(TIME_WINDOW)))
                .count();

        if (count >= MAX_TXN) {
            return Optional.of(createAlert(txn, FraudReason.HIGH_FREQUENCY));
        }

        // Rule 2. Location
        if (lastLocation != null && !lastLocation.equalsIgnoreCase(txn.getLocation())) {
            return Optional.of(createAlert(txn, FraudReason.LOCATION_MISMATCH));
        }

        store.recordUserTxn(userId, now, txn.getLocation());

        return Optional.empty();

    }

    private FraudAlert createAlert(Transaction txn, FraudReason reason) {
        FraudAlert alert = new FraudAlert();
        alert.setAlertId(UUID.randomUUID().toString());
        alert.setTransactionId(txn.getTransactionId());
        alert.setUserId(txn.getUserId());
        alert.setReason(reason);
        alert.setCreatedAt(Instant.now());
        return alert;
    }

}

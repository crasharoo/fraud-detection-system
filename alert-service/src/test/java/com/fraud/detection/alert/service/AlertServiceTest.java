package com.fraud.detection.alert.service;

import com.fraud.detection.common.model.FraudAlert;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class AlertServiceTest {

    private AlertService alertService = new AlertService();

    @Test
    void shouldHandleAlert() {
        FraudAlert alert = new FraudAlert();
        alert.setUserId("u1");

        alertService.handleAlerts(alert);
        // we just ensure system does not crash
    }

}

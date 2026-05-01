package com.fraud.detection.alert.consumer;

import com.fraud.detection.alert.service.AlertService;
import com.fraud.detection.common.model.FraudAlert;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class FraudAlertConsumerTest {

    @Mock
    private AlertService alertService;

    @InjectMocks
    private FraudAlertConsumer consumer;

    @Test
    void shouldCallServiceOnAlert() {
        FraudAlert alert = new FraudAlert();

        consumer.consume(alert);

        verify(alertService).handleAlerts(alert);
    }

}

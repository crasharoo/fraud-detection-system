package com.fraud.detection.transaction.service;

import com.fraud.detection.common.model.Transaction;
import com.fraud.detection.transaction.producer.TransactionProducer;
import com.fraud.detection.transaction.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

    @Mock
    private TransactionProducer producer;

    @InjectMocks
    private TransactionService service;

    @Test
    void shouldSendTransaction() {
        Transaction txn = new Transaction();
        txn.setTransactionId("tx1");
        txn.setUserId("u1");

        service.process(txn);

        verify(producer).sendTransaction(txn);
    }

}

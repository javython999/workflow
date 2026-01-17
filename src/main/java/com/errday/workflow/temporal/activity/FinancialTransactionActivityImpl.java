package com.errday.workflow.temporal.activity;

import com.errday.workflow.temporal.workflow.TransactionRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class FinancialTransactionActivityImpl implements FinancialTransactionActivity {

    @Override
    public void executeTransaction(TransactionRequest request) {
        log.info("executing transaction {}", request.getTransactionId());
    }
}

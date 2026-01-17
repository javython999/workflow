package com.errday.workflow.temporal.activity;

import com.errday.workflow.temporal.workflow.TransactionRequest;
import io.temporal.activity.ActivityInterface;
import io.temporal.activity.ActivityMethod;

@ActivityInterface
public interface FinancialTransactionActivity {

    @ActivityMethod
    void executeTransaction(TransactionRequest request);
}

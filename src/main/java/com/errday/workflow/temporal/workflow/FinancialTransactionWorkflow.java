package com.errday.workflow.temporal.workflow;

import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface FinancialTransactionWorkflow {

    @WorkflowMethod
    TransactionResult processTransaction(TransactionRequest request);
}

package com.errday.workflow.temporal.workflow;

public enum TransactionStatus {
    PENDING,
    VALIDATING,
    PROCESSING,
    COMPLETED,
    FAILED
}

package com.errday.workflow.consumer;

import com.errday.workflow.temporal.workflow.TransactionStatus;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public record Transaction(
        @JsonProperty("transaction_id") String transactionId,
        @JsonProperty("from_account_id") String fromAccountId,
        @JsonProperty("to_account_id") String toAccountId,
        @JsonProperty("transaction_type") TransactionType transactionType,
        @JsonProperty("amount") String amount,
        @JsonProperty("description") String description,
        @JsonProperty("status") TransactionStatus status,
        @JsonProperty("created_at") LocalDateTime createdAt,
        @JsonProperty("updated_at") LocalDateTime updatedAt
) {}

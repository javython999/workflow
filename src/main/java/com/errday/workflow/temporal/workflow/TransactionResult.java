package com.errday.workflow.temporal.workflow;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionResult {

    private final String transactionId;
    private final TransactionStatus status;
    private final String message;
    private final long processedAt;

    @JsonCreator
    public TransactionResult(
            @JsonProperty("transactionId") String transactionId,
            @JsonProperty("status") TransactionStatus status,
            @JsonProperty("message") String message,
            @JsonProperty("processedAt") Long processedAt
    ) {
        this.transactionId = transactionId;
        this.status = status;
        this.message = message;
        this.processedAt = processedAt != null ? processedAt : System.currentTimeMillis();
    }
}

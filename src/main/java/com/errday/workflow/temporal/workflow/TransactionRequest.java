package com.errday.workflow.temporal.workflow;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TransactionRequest {

    private final String transactionId;
    private final String fromAccountId;
    private final String toAccountId;
    private final BigDecimal amount;
    private final String transactionType;
    private final String description;

    @JsonCreator
    public TransactionRequest(
            @JsonProperty("transactionId") String transactionId,
            @JsonProperty("fromAccountId") String fromAccountId,
            @JsonProperty("toAccountId") String toAccountId,
            @JsonProperty("amount") BigDecimal amount,
            @JsonProperty("transactionType") String transactionType,
            @JsonProperty("description") String description
    ) {
        this.transactionId = transactionId;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
    }
}

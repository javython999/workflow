package com.errday.workflow.consumer;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum TransactionType {

    @JsonProperty("DEPOSIT")
    DEPOSIT,

    @JsonProperty("WITHDRAWAL")
    WITHDRAWAL,

    @JsonProperty("TRANSFER")
    TRANSFER
}

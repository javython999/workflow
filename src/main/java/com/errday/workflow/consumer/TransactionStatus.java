package com.errday.workflow.consumer;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum TransactionStatus {

    @JsonProperty("PENDING")
    PENDING,

    @JsonProperty("COMPLETED")
    COMPLETED,

    @JsonProperty("FAILED")
    FAILED
}

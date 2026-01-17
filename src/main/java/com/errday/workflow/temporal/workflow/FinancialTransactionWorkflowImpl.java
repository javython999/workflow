package com.errday.workflow.temporal.workflow;

import com.errday.workflow.temporal.activity.FinancialTransactionActivity;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;
import lombok.extern.slf4j.Slf4j;

import java.time.Duration;

@Slf4j
public class FinancialTransactionWorkflowImpl implements FinancialTransactionWorkflow {

    private final ActivityOptions activityOptions =
            ActivityOptions.newBuilder()
                    .setStartToCloseTimeout(Duration.ofMinutes(5))
                    .setRetryOptions(
                            RetryOptions.newBuilder()
                                    .setMaximumAttempts(3)
                                    .build()
                    )
                    .build();

    private final FinancialTransactionActivity activities =
            Workflow.newActivityStub(FinancialTransactionActivity.class, activityOptions);

    @Override
    public TransactionResult processTransaction(TransactionRequest request) {
        try {
            log.info("processing transaction {}", request.getTransactionId());

            activities.executeTransaction(request);

            log.info("finished transaction {}", request.getTransactionId());

            return new TransactionResult(
                    request.getTransactionId(),
                    TransactionStatus.COMPLETED,
                    "거래 성공",
                    null
            );

        } catch (Exception ex) {
            log.error(ex.getMessage(), ex);

            return new TransactionResult(
                    request.getTransactionId(),
                    TransactionStatus.FAILED,
                    "거래 실패: " + ex.getMessage(),
                    null
            );
        }
    }
}

package com.errday.workflow.service;

import com.errday.workflow.config.TemporalConfig;
import com.errday.workflow.temporal.activity.FinancialTransactionActivityImpl;
import com.errday.workflow.temporal.workflow.FinancialTransactionWorkflow;
import com.errday.workflow.temporal.workflow.FinancialTransactionWorkflowImpl;
import com.errday.workflow.temporal.workflow.TransactionRequest;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class TemporalWorkflowService {

    private final WorkflowClient workflowClient;
    private final WorkerFactory workerFactory;
    private final Worker financialWorker;
    private final FinancialTransactionActivityImpl financialTransactionActivityImpl;

    @PostConstruct
    public void registerWorkflowAndActivities() {
        financialWorker.registerWorkflowImplementationTypes(FinancialTransactionWorkflowImpl.class);
        financialWorker.registerActivitiesImplementations(financialTransactionActivityImpl);

        try {
            workerFactory.start();
            log.info("Started workflow worker");
        } catch (Exception ex) {
            log.error("Failed to start workflow worker", ex);
        }
    }

    public String startTransactionWorkflow(TransactionRequest request) {
        try {
            WorkflowOptions options = WorkflowOptions.newBuilder()
                    .setTaskQueue(TemporalConfig.FINANCIAL_TASK_QUEUE)
                    .setWorkflowId("transaction-" + request.getTransactionId())
                    .setWorkflowExecutionTimeout(Duration.ofMinutes(10))
                    .build();

            FinancialTransactionWorkflow workflow =
                    workflowClient.newWorkflowStub(
                            FinancialTransactionWorkflow.class,
                            options
                    );

            WorkflowClient.start(
                    workflow::processTransaction,
                    request
            );

            log.info("workflow 시작됨!! transaction-{}", request.getTransactionId());

            return "success";
        } catch (Exception ex) {
            throw ex;
        }
    }
}

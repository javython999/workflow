package com.errday.workflow.consumer;

import com.errday.workflow.service.TemporalWorkflowService;
import com.errday.workflow.temporal.workflow.TransactionRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.util.Base64;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventConsumer {

    private final ObjectMapper objectMapper;
    private final TemporalWorkflowService temporalWorkflowService;

    @KafkaListener(topics = "${app.kafka.topics.customers}")
    public void consumeEvents(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset,
            Acknowledgment ack
    ) {
        log.info("Consuming topic {}", topic);
        ack.acknowledge();
    }

    @KafkaListener(topics = "${app.kafka.topics.accounts}")
    public void consumeAccountEvents(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset,
            Acknowledgment ack
    ) {
        log.info("Consuming topic {}", topic);
        ack.acknowledge();
    }

    @KafkaListener(topics = "${app.kafka.topics.transactions}")
    public void consumeTransactionEvents(
            @Payload String message,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
            @Header(KafkaHeaders.OFFSET) long offset,
            Acknowledgment ack
    ) {
        try {
            log.info("message : {}", message);

            Transaction value = objectMapper.readValue(message, Transaction.class);

            log.info("converted value {}", value);

            startWorkflow(value);
            ack.acknowledge();
        } catch (Exception e) {
            log.error("Failed to consume transaction event", e);
            // 전략적으로 DLQ or ack 미호출 고려 가능
        }
    }

    private void startWorkflow(Transaction e) {
        TransactionRequest transactionRequest =
                new TransactionRequest(
                        e.transactionId(),
                        e.fromAccountId(),
                        e.toAccountId(),
                        decodeAmount(e.amount()),
                        e.transactionType().name(),
                        e.description()
                );

        temporalWorkflowService.startTransactionWorkflow(transactionRequest);
    }

    private BigDecimal decodeAmount(String encodedAmount) {
        try {
            if (encodedAmount == null || encodedAmount.isBlank()) {
                return BigDecimal.ZERO;
            }

            byte[] decodedBytes =
                    Base64.getDecoder().decode(encodedAmount);

            ByteBuffer buffer =
                    ByteBuffer.wrap(decodedBytes);

            return BigDecimal.valueOf(buffer.getLong());
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }
}

package com.midas.core.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.midas.core.model.Transaction;
import com.midas.core.service.TransactionService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TransactionConsumer {

    private static final Logger logger = LoggerFactory.getLogger(TransactionConsumer.class);

    private final TransactionService transactionService;
    private final ObjectMapper objectMapper;

    public TransactionConsumer(TransactionService transactionService) {
        this.transactionService = transactionService;
        this.objectMapper = new ObjectMapper();
    }

    @KafkaListener(topics = "transactions", groupId = "midas-group")
    public void consume(ConsumerRecord<String, String> record) {
        try {
            String json = record.value();
            Transaction transaction = objectMapper.readValue(json, Transaction.class);
            logger.info("Consumed transaction: {}", transaction.getTransactionId());
            transactionService.processTransaction(transaction);
        } catch (Exception e) {
            logger.error("Error processing transaction from Kafka: {}", e.getMessage(), e);
        }
    }
}

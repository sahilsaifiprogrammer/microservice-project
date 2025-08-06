package com.midas.core.client;

import com.midas.core.model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class IncentiveClient {

    private static final Logger logger = LoggerFactory.getLogger(IncentiveClient.class);
    private static final String INCENTIVE_API_URL = "http://localhost:8081/incentives"; // Change if needed

    private final RestTemplate restTemplate = new RestTemplate();

    public void sendIncentive(Transaction transaction) {
        try {
            restTemplate.postForObject(INCENTIVE_API_URL, transaction, String.class);
            logger.info("Incentive sent for transactionId: {}", transaction.getTransactionId());
        } catch (Exception e) {
            logger.error("Failed to send incentive: {}", e.getMessage());
        }
    }
}

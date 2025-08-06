package com.midas.core.service.impl;

import com.midas.core.client.IncentiveClient;
import com.midas.core.model.Transaction;
import com.midas.core.repository.TransactionRepository;
import com.midas.core.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private IncentiveClient incentiveClient;

    @Override
    public Transaction processTransaction(Transaction transaction) {
        // Basic validation
        if (transaction.getAmount() <= 0) {
            transaction.setValid(false);
        } else {
            transaction.setValid(true);
            // Send to incentive API
            incentiveClient.sendIncentive(transaction);
        }

        return transactionRepository.save(transaction);
    }
}

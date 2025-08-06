package com.midas.core.service;

import com.midas.core.model.Transaction;

public interface TransactionService {
    Transaction processTransaction(Transaction transaction);
}

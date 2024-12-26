package org.example.service;

import org.example.DAO.Impl.TransactionDAOImpl;
import org.example.service.DI.Inject;

public class TransactionService {
    @Inject
    private TransactionDAOImpl transactionDAOImpl;

    public TransactionDAOImpl getTransactionDAOImpl() {
        return transactionDAOImpl;
    }
}

package service;

import DAO.Impl.TransactionDAOImpl;
import DI.Inject;

public class TransactionService {
    @Inject
    private TransactionDAOImpl transactionDAOImpl;

    public TransactionDAOImpl getTransactionDAOImpl() {
        return transactionDAOImpl;
    }
}

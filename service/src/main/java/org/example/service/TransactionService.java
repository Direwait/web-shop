package org.example.service;

import lombok.Getter;
import org.example.DAO.Impl.TransactionDAOImpl;

@Getter
public class TransactionService {
    private TransactionDAOImpl transactionDAOImpl;
    public TransactionService (TransactionDAOImpl transactionDAO) {
        this.transactionDAOImpl = transactionDAO;
    }
    public TransactionService() {
    }

    public void getALL(){
        transactionDAOImpl.getAll();
    }

}

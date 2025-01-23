package org.example.service;

import lombok.Getter;
import lombok.Setter;
import org.example.DAO.Impl.TransactionDAOImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Getter
@Service
public class TransactionService {
    @Autowired
    private TransactionDAOImpl transactionDAOImpl;

    public void getALL(){
        transactionDAOImpl.getAll();
    }

}

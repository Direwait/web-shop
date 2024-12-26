package org.example.DAO;

import org.example.model.Transaction;

import java.sql.SQLException;
import java.util.List;

public interface TransactionDAO {
    Transaction create(Transaction transaction) throws SQLException;

    Transaction getById(int transactionId);

    List<Transaction> getAll();

    Transaction update(Transaction transaction, int transactionId) throws SQLException;

    Transaction delete(int transactionId) throws SQLException;
}
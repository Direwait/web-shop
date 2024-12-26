package org.example.DAO.Impl;

import org.example.DAO.TransactionDAO;
import org.example.model.Transaction;
import org.example.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements TransactionDAO {
    private static final String SELECT_BY_ID = """
            SELECT * FROM transactions WHERE transaction_id = ? ;
            """;
    private static final String SELECT_FROM_TRANSACTION = """
            SELECT * from transactions ;
            """;
    private static final String INSERT_INTO_TRANSACTION = """
            INSERT INTO transactions(
            order_id,
            transaction_date,
            transaction_amount,
            transaction_points)
            VALUES (?,?,?,?);
            """;
    private static final String UPDATE_TRANSACTION_BY_ID = """
            UPDATE transactions SET
            order_id = ?,
            transaction_date = ?,
            transaction_amount = ?,
            transaction_points = ?
            WHERE transaction_id = ?;
            """;
    private static final String DELETE_TRANSACTION_BY_ID = """
            DELETE FROM transactions WHERE transaction_id = ? ;
            """;
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String ORDER_ID = "order_id";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String TRANSACTION_AMOUNT = "transaction_amount";
    private static final String TRANSACTION_POINTS = "transaction_points";

    @Override
    public Transaction create(Transaction transaction) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_INTO_TRANSACTION)
        ) {
            preparedStatement.setInt(1, transaction.getOrderId());
            preparedStatement.setDate(2, transaction.getTransactionDate());
            preparedStatement.setInt(3, transaction.getTransactionAmount());
            preparedStatement.setInt(4, transaction.getTransactionPoints());
            preparedStatement.executeUpdate();
            return transaction;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Transaction getById(int transactionId) {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_BY_ID);
        ) {
            preparedStatement.setInt(1, transactionId);
            ResultSet resultSet = preparedStatement.executeQuery();
            Transaction transaction = new Transaction();
            while (resultSet.next()) {
                transaction.setTransactionId(resultSet.getInt(TRANSACTION_ID));
                transaction.setOrderId(resultSet.getInt(ORDER_ID));
                transaction.setTransactionDate(resultSet.getDate(TRANSACTION_DATE));
                transaction.setTransactionAmount(resultSet.getInt(TRANSACTION_AMOUNT));
                transaction.setTransactionPoints(resultSet.getInt(TRANSACTION_POINTS));
            }
            return transaction;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Transaction> getAll() {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_FROM_TRANSACTION);
             ResultSet resultSet = preparedStatement.executeQuery()
        ) {
            List<Transaction> transactions = new ArrayList<>();
            while (resultSet.next()) {
                Transaction transaction = new Transaction();
                transaction.setTransactionId(resultSet.getInt(TRANSACTION_ID));
                transaction.setOrderId(resultSet.getInt(ORDER_ID));
                transaction.setTransactionDate(resultSet.getDate(TRANSACTION_DATE));
                transaction.setTransactionAmount(resultSet.getInt(TRANSACTION_AMOUNT));
                transaction.setTransactionPoints(resultSet.getInt(TRANSACTION_POINTS));
                transactions.add(transaction);
            }
            return transactions;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Transaction update(Transaction transaction, int transactionId) throws SQLException {
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_TRANSACTION_BY_ID)
        ) {
            preparedStatement.setInt(1, transaction.getOrderId());
            preparedStatement.setDate(2, transaction.getTransactionDate());
            preparedStatement.setInt(3, transaction.getTransactionAmount());
            preparedStatement.setInt(4, transaction.getTransactionPoints());
            preparedStatement.setInt(5, transactionId);
            preparedStatement.executeUpdate();
            return transaction;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Transaction delete(int transactionId) throws SQLException {
        Transaction transaction = this.getById(transactionId);
        try (Connection connection = ConnectionManager.open();
             PreparedStatement preparedStatementClient = connection.prepareStatement(DELETE_TRANSACTION_BY_ID)
        ) {
            preparedStatementClient.setInt(1, transactionId);
            preparedStatementClient.executeUpdate();
            return transaction;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public TransactionDAOImpl() {
    }
}

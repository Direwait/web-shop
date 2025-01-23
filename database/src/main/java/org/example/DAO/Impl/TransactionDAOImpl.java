
package org.example.DAO.Impl;

import org.example.DAO.TransactionDAO;
import org.example.model.Transaction;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;


import java.sql.SQLException;

import java.util.List;

@Repository
public class TransactionDAOImpl implements TransactionDAO {
    @Override
    public Transaction create(Transaction transactionEntity) throws SQLException {
        org.hibernate.Transaction transaction = null;
        try(Session session= HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(transactionEntity);
            transaction.commit();
            return transactionEntity;
        } catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public Transaction getById(int transactionId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Transaction.class, transactionId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Transaction> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Transaction", Transaction.class).list(); // Получаем все объекты
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Transaction update(Transaction transactionEntity, int transactionId) {
        org.hibernate.Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            transactionEntity.setTransactionId(transactionId);
            session.merge(transactionEntity);
            transaction.commit();
            return transactionEntity;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public Transaction delete(int transactionId) {
        org.hibernate.Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Transaction transactionEntity = session.get(Transaction.class, transactionId);
            if (transactionEntity != null) {
                session.delete(transactionEntity);
            }
            transaction.commit();
            return transactionEntity;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public TransactionDAOImpl() {
    }
}
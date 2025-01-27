package org.example.DAO.Impl;

import org.example.DAO.FeedbackDAO;
import org.example.model.Client;
import org.example.model.Feedback;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;

@Repository
public class FeedbackDAOImpl implements FeedbackDAO {
    @Override
    public Feedback create(Feedback feedback) throws SQLException {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(feedback);
            transaction.commit();
            return feedback;
        } catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public Feedback getById(int feedbackId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Feedback.class, feedbackId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Feedback> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Feedback", Feedback.class).list(); // Получаем все объекты
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Feedback update(Feedback feedback, int feedbackId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            feedback.setFeedbackId(feedbackId);
            session.update(feedback);
            transaction.commit();
            return feedback;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }


    @Override
    public Feedback delete(int feedbackId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Feedback feedback = session.get(Feedback.class, feedbackId);
            if (feedback != null) {
                session.remove(feedback);
            }
            transaction.commit();
            return feedback;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public FeedbackDAOImpl() {
    }
}
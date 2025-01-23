
package org.example.DAO.Impl;

import org.example.DAO.RewardDAO;
import org.example.model.Reward;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;

@Repository
public class RewardDAOImpl implements RewardDAO {
    @Override
    public Reward create(Reward reward) throws SQLException {
        Transaction transaction = null;
        try(Session session= HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(reward);
            transaction.commit();
            return reward;
        } catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public Reward getById(int rewardId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Reward.class, rewardId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Reward> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Reward", Reward.class).list(); // Получаем все объекты
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Reward update(Reward reward, int rewardId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            reward.setRewardId(rewardId);
            session.merge(reward);
            transaction.commit();
            return reward;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public Reward delete(int rewardId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Reward reward = session.get(Reward.class, rewardId);
            if (reward != null) {
                session.delete(reward);
            }
            transaction.commit();
            return reward;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public RewardDAOImpl() {
    }
}

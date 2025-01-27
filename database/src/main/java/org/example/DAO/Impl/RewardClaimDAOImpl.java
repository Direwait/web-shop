
package org.example.DAO.Impl;

import jakarta.transaction.Transactional;
import org.example.DAO.RewardClaimDAO;
import org.example.model.RewardClaim;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;

@Repository
public class RewardClaimDAOImpl implements RewardClaimDAO {
    @Override
    public RewardClaim create(RewardClaim rewardClaim) throws SQLException {
        Transaction transaction = null;
        try(Session session= HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(rewardClaim);
            transaction.commit();
            return rewardClaim;
        } catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public RewardClaim getById(int rewardClaimId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(RewardClaim.class, rewardClaimId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<RewardClaim> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM RewardClaim", RewardClaim.class).list(); // Получаем все объекты
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public RewardClaim update(RewardClaim rewardClaim, int rewardClaimId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            rewardClaim.setRewardClaimId(rewardClaimId);
            session.merge(rewardClaim);
            transaction.commit();
            return rewardClaim;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public RewardClaim delete(int rewardClaimId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            RewardClaim rewardClaim = session.get(RewardClaim.class, rewardClaimId);
            if (rewardClaim != null) {
                session.remove(rewardClaim);
            }
            transaction.commit();
            return rewardClaim;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public RewardClaimDAOImpl() {
    }
}
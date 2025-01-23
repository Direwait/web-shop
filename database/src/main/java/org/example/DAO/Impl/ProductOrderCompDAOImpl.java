
package org.example.DAO.Impl;


import org.example.DAO.ProductOrderCompDAO;
import org.example.model.ProductOrderComp;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;

@Repository
public class ProductOrderCompDAOImpl implements ProductOrderCompDAO {


    @Override
    public ProductOrderComp create(ProductOrderComp productOrderComp) throws SQLException {
        Transaction transaction = null;
        try(Session session= HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(productOrderComp);
            transaction.commit();
            return productOrderComp;
        } catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp getByOrderId(int orderId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(ProductOrderComp.class, orderId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp getByClientId(int clientId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(ProductOrderComp.class, clientId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ProductOrderComp> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM ProductOrderComp", ProductOrderComp.class).list(); // Получаем все объекты
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp updateByOrder(ProductOrderComp productOrderComp, int orderId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            productOrderComp.setOrderId(orderId);
            session.merge(productOrderComp);
            transaction.commit();
            return productOrderComp;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp updateByProduct(ProductOrderComp productOrderComp, int productId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            productOrderComp.setProductId(productId);
            session.merge(productOrderComp);
            transaction.commit();
            return productOrderComp;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp deleteByOrder(int orderId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            ProductOrderComp productOrderComp = session.get(ProductOrderComp.class, orderId);
            if (productOrderComp != null) {
                session.delete(productOrderComp);
            }
            transaction.commit();
            return productOrderComp;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public ProductOrderComp deleteByClient(int clientId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            ProductOrderComp productOrderComp = session.get(ProductOrderComp.class, clientId);
            if (productOrderComp != null) {
                session.delete(productOrderComp);
            }
            transaction.commit();
            return productOrderComp;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public ProductOrderCompDAOImpl() {
    }
}
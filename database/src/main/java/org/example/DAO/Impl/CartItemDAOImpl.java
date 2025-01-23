package org.example.DAO.Impl;
import org.example.DAO.CartItemDAO;
import org.example.model.CartItem;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;

@Repository
public class CartItemDAOImpl implements CartItemDAO {
    @Override
    public CartItem create(CartItem cartItem) throws SQLException {
        Transaction transaction = null;
        try(Session session= HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(cartItem);
            transaction.commit();
            return cartItem;
        } catch (RuntimeException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public CartItem getById(int cartItemId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(CartItem.class, cartItemId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<CartItem> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM CartItem", CartItem.class).list(); // Получаем все объекты
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public CartItem update(CartItem cartItem, int cartItemId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            cartItem.setCartId(cartItemId);
            session.merge(cartItem);
            transaction.commit();
            return cartItem;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public CartItem delete(int cartItemId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            CartItem cartItem = session.get(CartItem.class, cartItemId);
            if (cartItem != null) {
                session.delete(cartItem);
            }
            transaction.commit();
            return cartItem;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    public CartItemDAOImpl() {
    }
}
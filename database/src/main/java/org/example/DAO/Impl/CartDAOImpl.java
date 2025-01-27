
package org.example.DAO.Impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.DAO.CartDAO;
import org.example.model.Cart;
import org.example.model.Client;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.SQLException;
import java.util.List;

@Repository
public class CartDAOImpl implements CartDAO {

    @Override
    public Cart create(Cart cart) throws SQLException {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(cart);
            transaction.commit();
            return cart;
        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException();
        }
    }

    @Override
    public Cart getById(int cartId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Cart.class, cartId);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Cart> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Cart", Cart.class).list(); // Получаем все объекты
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Cart update(Cart cart, int cartId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Cart existingCart = session.get(Cart.class, cartId);

            existingCart.setClientId(cart.getClientId());
            session.update(existingCart);
            transaction.commit();
            return cart;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    public Cart delete(int cartId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Cart cart = session.get(Cart.class, cartId);
            if (cart != null) {
                session.delete(cart);
            }
            transaction.commit();
            return cart;
        } catch (Exception e) {
            if (transaction != null){
                transaction.rollback();
            }
            throw new RuntimeException(e);
        }
    }
    public CartDAOImpl() {
    }
}
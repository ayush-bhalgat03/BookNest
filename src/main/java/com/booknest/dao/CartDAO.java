package com.booknest.dao;

import com.booknest.model.Cart;
import com.booknest.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class CartDAO {
    public boolean addToCart(Cart cart) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(cart);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public List<Cart> getCartItemsByUserId(long userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Cart c WHERE c.userId = :userId";
            Query<Cart> query = session.createQuery(hql);
            query.setParameter("userId", userId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void clearCartByUserId(Long userId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            String hql = "DELETE FROM Cart WHERE userId = :userId";
            int deletedEntities = session.createQuery(hql)
                    .setParameter("userId", userId)
                    .executeUpdate();

            transaction.commit();
            System.out.println("Deleted " + deletedEntities + " cart items for userId: " + userId);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}

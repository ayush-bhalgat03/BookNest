package com.booknest.test;

import com.booknest.model.User;
import com.booknest.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AuthTest {
    public static void main(String[] args) {
        User testUser = new User();
        testUser.setUsername("ayush");
        testUser.setEmail("ayush@example.com");
        testUser.setPassword("123456");
        testUser.setRole(User.Role.CUSTOMER);

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(testUser);
            transaction.commit();
            System.out.println("User saved successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            User retrieved = session.createQuery("FROM User WHERE username = :username", User.class)
                    .setParameter("username", "ayush")
                    .uniqueResult();
            if (retrieved != null) {
                System.out.println("Found user: " + retrieved.getUsername() + ", Role: " + retrieved.getRole());
            } else {
                System.out.println("User not found.");
            }
        }
    }
}

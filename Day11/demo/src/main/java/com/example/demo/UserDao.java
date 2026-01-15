package com.example.demo;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class UserDao {

    // CREATE
    public void saveUser(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(user);

        tx.commit();
        session.close();

        System.out.println("User saved successfully");
    }

    // RETRIEVE
    public User getUser(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        User user = session.find(User.class, id);

        session.close();
        return user;
    }

    // UPDATE
    public void updateUser(int id, String newName) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        User user = session.find(User.class, id);
        if (user != null) {
            user.setName(newName);
        }

        tx.commit();
        session.close();

        System.out.println("User updated successfully");
    }

    // DELETE
    public void deleteUser(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        User user = session.find(User.class, id);
        if (user != null) {
            session.remove(user);
        }

        tx.commit();
        session.close();

        System.out.println("User deleted successfully");
    }
}

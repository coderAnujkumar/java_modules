package com.example.app;

import com.example.dao.UserDAO;
import com.example.hibernate_crud.entity.User;
import com.example.util.HibernateUtil;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();

        // Create users
        User user1 = new User(101,"Anuj", "anuj@example.com", "India");
        User user2 = new User(102,"Rita", "rita@example.com", "Nepal");

        Integer id1 = dao.saveUser(user1);
        Integer id2 = dao.saveUser(user2);
        System.out.println("Saved users with IDs: " + id1 + ", " + id2);

        // Read all users
        List<User> users = dao.getAllUsers();
        System.out.println("All users:");
        users.forEach(System.out::println);

        // Update a user
        User u = dao.getUserById(id1);
        System.out.println("Before update: " + u);
        u.setCountry("India - Delhi");
        dao.updateUser(u);
        System.out.println("After update: " + dao.getUserById(id1));

        // Delete a user
        dao.deleteUser(id2);
        System.out.println("After deletion, all users:");
        dao.getAllUsers().forEach(System.out::println);

        HibernateUtil.shutdown();
    }
}

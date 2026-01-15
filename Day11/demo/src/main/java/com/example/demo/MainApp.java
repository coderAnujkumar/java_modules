package com.example.demo;

public class MainApp {

    public static void main(String[] args) {

        UserDao dao = new UserDao();

        // CREATE
        User u = new User("Junaid", "junaid@gmail.com");
        dao.saveUser(u);

//        // RETRIEVE
//        User user = dao.getUser(1);
//        if (user != null) {
//            System.out.println(user);
//        }
//
//        // UPDATE
//        dao.updateUser(1, "Aniket");
//
//        // DELETE
//        dao.deleteUser(2);

        // SHUTDOWN
        HibernateUtil.shutdown();
    }
}

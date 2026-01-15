package com.example.function;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.demo.HibernateUtil;
import com.example.demo.User;

public class DeleteUserMain {

	public static void main(String[] args) {
		Session session= HibernateUtil.getSessionFactory().openSession();
		Transaction tx= session.beginTransaction();
		User u= session.find(User.class,2);
		session.remove(u);
		tx.commit();
		session.close();
		System.out.println("Delete done");
	}

}

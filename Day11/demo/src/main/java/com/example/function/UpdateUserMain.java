package com.example.function;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.demo.HibernateUtil;
import com.example.demo.User;

public class UpdateUserMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx= session.beginTransaction();
		User u = session.find(User.class, 1);
		u.setName("Aniket");
		tx.commit();
		session.close();
		System.out.println("Student Updated");
	}

}

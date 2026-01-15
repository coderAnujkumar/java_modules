package com.example.function;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.demo.HibernateUtil;
import com.example.demo.User;

public class AdduserMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		User u = new User("Junaid","junaid@gmail");
		session.save(u);
		tx.commit();
		session.close();
	}
}

package com.example.function;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.demo.HibernateUtil;
import com.example.demo.User;

public class RetriveUserMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session session=HibernateUtil.getSessionFactory().openSession();
//		We don't need to transaction because we are not using any trancsation query
		User u= session.find(User.class, 1);
		System.out.println("retrivel succesfully");
		session.close();
	}

}

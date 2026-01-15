package example.entity;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.Session;


public class CreateProjectMain {

public static void main(String[] args) {


//		configuration Hibernate
		Configuration cfg = new Configuration();
		cfg = cfg.configure();
		
		
		SessionFactory factory =null;
		Session sessionObj=null;
		
		try {
			factory = cfg.buildSessionFactory();
			sessionObj = factory.openSession();
			Project myProject = new Project(102,"student Managment","C++",16);
			//Obtain transaction;
			Transaction tx = sessionObj.beginTransaction();
			//Store  data into DB
			sessionObj.persist(myProject);
			
			// commit the transaction to save changes
			tx.commit();
			sessionObj.close();
			factory.close();
			System.out.println("transaction done");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	

	}
}

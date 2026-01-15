package example.entity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteProjectMAin {

	public static void main(String[] args) {
//		configuration Hibernate
		Configuration cfg = new Configuration();
		cfg = cfg.configure();
		
		
		SessionFactory factory =null;
		Session sessionObj=null;
		
		try {
			factory = cfg.buildSessionFactory();
			sessionObj = factory.openSession();
			//Obtain transaction;
			Transaction tx = sessionObj.beginTransaction();
            // Step 1: Get existing record by ID
            Project project = sessionObj.get(Project.class, 102);

            if (project != null) {

                // Step 2: Delete the object
                sessionObj.remove(project);

                System.out.println("Project deleted successfully!");

            } else {
                System.out.println("Project not found.");
            }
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

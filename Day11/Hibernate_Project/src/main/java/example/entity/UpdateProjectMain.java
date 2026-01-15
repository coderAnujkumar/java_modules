package example.entity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateProjectMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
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
			//Store  data into DB this is for insert value
			// this is for update value
			Project existingProject = sessionObj.get(Project.class, 102);

            if (existingProject != null) {
                // Step 2: Modify fields
                existingProject.setTitle("Student managment");
                existingProject.setMainTech("C++,DSA");
                existingProject.setDuration(20);

                // No need to call session.update()
                // Hibernate automatically updates persistent objects
                System.out.println("Record Updated!");
            } else {
                System.out.println("Project with ID 102 not found.");
            }
            
            // Step 1: Get existing record by ID
           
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

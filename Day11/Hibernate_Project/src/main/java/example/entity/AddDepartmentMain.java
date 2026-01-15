package example.entity;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.utils.HibernetUtils;

public class AddDepartmentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(
				SessionFactory factory=HibernetUtils.getSessionFactroy();
				Session SessonObj=factory.openSession()
				){
			Department e1=new Department(11,"IT","PUNE",null);
			Department e2=new Department(12,"HR","DELHI",null);
			Transaction tx=SessonObj.beginTransaction();
			SessonObj.persist(e1);
			SessonObj.persist(e2);
		
			tx.commit();
			System.out.println("Department done");
		} catch (HibernateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

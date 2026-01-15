package example.entity;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.utils.HibernetUtils;

public class AddEmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(
				SessionFactory factory=HibernetUtils.getSessionFactroy();
				Session SessonObj=factory.openSession()
				){
			Employee e1=new Employee(101,"Naveen",200900);
			Employee e2=new Employee(102,"Rakesh",150002);
			Employee e3=new Employee(103,"Anuj Kumar",230002);
			Employee e4=new Employee(104,"Aabhas",152000);
			Employee e5=new Employee(105,"Aniket",200300);
			Employee e6=new Employee(106,"junaid",150030);
			Transaction tx=SessonObj.beginTransaction();
			SessonObj.persist(e1);
			SessonObj.persist(e2);
			SessonObj.persist(e3);
			SessonObj.persist(e4);
			SessonObj.persist(e5);
			SessonObj.persist(e6);
			tx.commit();
			System.out.println("Employee done");
		} catch (HibernateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

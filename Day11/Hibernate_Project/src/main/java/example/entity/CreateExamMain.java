package example.entity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.utils.HibernetUtils;


public class CreateExamMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(SessionFactory factory=HibernetUtils.getSessionFactroy();
				Session SessionObj=factory.openSession()){
//			Exam examObj=new Exam("E01","Core java","Thoery",60);
			Exam examObj=new Exam("E02","Adv java","Practical",90);
			Transaction tx =SessionObj.beginTransaction();
			SessionObj.persist(examObj);
			tx.commit();
			System.out.println("Exam create sussefuly");
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}

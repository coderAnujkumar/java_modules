package example.entity;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.utils.HibernetUtils;

public class UpdateExamMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(SessionFactory factory=HibernetUtils.getSessionFactroy();
				Session SessionObj=factory.openSession()){
//			Class<Exam> examClassType=Exam.class;
//			Object examCode="E01";
			Exam foundExamm=SessionObj.find(Exam.class,"E02");
			if(foundExamm!=null) {
				Transaction tx= SessionObj.beginTransaction();
				foundExamm.setName("C++");
				foundExamm.setType("DSA");
				tx.commit();
				System.out.println("update completly");
			}
			System.out.println(foundExamm);
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}

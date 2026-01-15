package example.entity;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import example.utils.HibernetUtils;

public class FromClauseMain {

	public static void main(String[] args) {
// this class loads all the records from exam_master table and displays them
		try(
				
				SessionFactory factory=HibernetUtils.getSessionFactroy();
				
				Session SessionObj=factory.openSession()){
			String hqlQuery="from Exam ex";
			Query<Exam> queryRef=SessionObj.createQuery(hqlQuery, Exam.class);
			List<Exam>examList=queryRef.getResultList();
//			for(Exam currentExam:examList) {
//				System.out.println(currentExam);
//			}
			for(Exam currentExam:examList) {
				System.out.println(currentExam.getName());
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

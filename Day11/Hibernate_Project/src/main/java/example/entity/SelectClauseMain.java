package example.entity;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import example.utils.HibernetUtils;

public class SelectClauseMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		try(
				SessionFactory factory=HibernetUtils.getSessionFactroy();
				Session SessonObj=factory.openSession()
				){
			String  hqlQuery="Select ex.name,ex.duration from Exam ex";
			Query<Object[]> queryRef=SessonObj.createQuery(hqlQuery,Object[].class);
			List<Object[]> dataList=queryRef.getResultList();
			for(Object[] data:dataList) {
				Object examName=data[0];
				Object examDuratione=data[1];
				System.out.println("Name: "+examName+"," +"Duration "+examDuratione);
				
			}
		} catch (HibernateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

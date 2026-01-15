package example.entity;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import example.bean.ExamNameAndDuration;
import example.utils.HibernetUtils;

public class ConstructorExpresionClauseMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		try(
				SessionFactory factory=HibernetUtils.getSessionFactroy();
				Session SessonObj=factory.openSession()
				){
			String  hqlQuery="Select new example.bean.ExamNameAndDuration( ex.name,ex.duration) from Exam ex";
			Query<ExamNameAndDuration> queryRef=SessonObj.createQuery(hqlQuery,ExamNameAndDuration.class);
			List<ExamNameAndDuration> dataList=queryRef.getResultList();
			for(ExamNameAndDuration data:dataList) {
				Object examName=data.getExamName();
				Object examDuratione=data.getExamDuration();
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

package example.entity;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import example.utils.HibernetUtils;

public class LinkEmployeesToDepartmentsMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(
				SessionFactory factory=HibernetUtils.getSessionFactroy();
				Session SessonObj=factory.openSession()
				){
			// Loading all the Employee:
			Employee emp1=SessonObj.find(Employee.class, 101);
			Employee emp2=SessonObj.find(Employee.class, 102);
			Employee emp3=SessonObj.find(Employee.class, 103);
			Employee emp4=SessonObj.find(Employee.class, 104);
			Employee emp5=SessonObj.find(Employee.class, 105);
			Employee emp6=SessonObj.find(Employee.class, 106);
			// Loading all the department to which employees are to be linked
			Department dept1=SessonObj.find(Department.class,11);
			Department dept2=SessonObj.find(Department.class,12);
			Transaction tx=SessonObj.beginTransaction();
				// Populating List Of Employees:EMP1,EMP2
			List<Employee> empList=List.of(emp1,emp2,emp6);
			dept1.setEmployee_list(empList);
			//Adding remaing employees one by one to 2nd Dept
			dept2.addEmployee(emp3);
			dept2.addEmployee(emp4);
			dept2.addEmployee(emp5);
		
			
			tx.commit();
			System.out.println("EMployee LINK");
		}  catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

package example.jdbc;

import java.util.List;

public class EmployeeGetAllMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmployeeDao dao=new EmployeeDao();
		List<Employee> list=dao.getAll();
		
		for(Employee employee: list) {
			System.out.println(employee);
		}

	}

}

package example.jdbc;

public class EmployeeUpdateMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 EmployeeDao dao = new EmployeeDao();
	        Employee emp = dao.get(101);
	        if (emp != null) {
	            emp.setSalary(emp.getSalary() + 5000);
	            emp.setDept("HR");

	            if (dao.update(emp))
	                System.out.println("Employee Updated!");
	        }

	}

}

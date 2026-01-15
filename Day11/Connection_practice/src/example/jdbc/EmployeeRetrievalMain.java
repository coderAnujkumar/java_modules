package example.jdbc;

public class EmployeeRetrievalMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeDao dao=new EmployeeDao();
		Employee emp=dao.get(101);
		if (emp != null) 
            System.out.println(emp);
        else
            System.out.println("Employee not found!");

	}

}

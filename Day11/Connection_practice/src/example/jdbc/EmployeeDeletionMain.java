package example.jdbc;

public class EmployeeDeletionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EmployeeDao dao=new EmployeeDao();
		boolean obj=dao.delete(112);
		if(obj==true) {
			System.out.println("Employee Deleted!");
		} else {
	            System.out.println("Deletion Failed!");
		}

	}

}

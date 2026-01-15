package example.jdbc;

public class EmployeeInsertionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Employee emp=new Employee(101,"Anuj","Manager",50000.0);
		Employee emp=new Employee(102,"Aniket","Software doveloper",40000.0);
		EmployeeDao dao=new EmployeeDao();
		if (dao.insert(emp)) {
            System.out.println("Employee Inserted!");
        } else {
            System.out.println("Failed to insert!");
        }

	}

}

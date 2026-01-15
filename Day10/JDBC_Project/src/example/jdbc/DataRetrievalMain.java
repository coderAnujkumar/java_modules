package example.jdbc;
import java.sql.*;
public class DataRetrievalMain {

	public static void main(String[] args) {
		// program to retrieve data from DB using SELECT query and Disply it.
		
//		step 1. load the driver : driver is a java class
		String driverClass="com.mysql.cj.jdbc.Driver";
		try {
			Class.forName(driverClass);
			System.out.println("Driver loaded");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		step 2 stablish connection
		String connectionUrl="jdbc:mysql://localhost:3306/cdac";
		String USER="root";
		String PASSWORD="@nujkumar26";
		Connection dbConnection=null;
		Statement stmt=null;
		ResultSet rs=null;
		try {
			dbConnection=DriverManager.getConnection(connectionUrl, USER, PASSWORD);
			System.out.println("connected databaese");
//			Step 3  obtain Some Query
			stmt=dbConnection.createStatement();
//			Step 4 execute sql query
			String sqlQuery = "SELECT student_name,student_city,student_id FROM students ";
			rs=stmt.executeQuery(sqlQuery);
			while(rs.next()) {
				String name=rs.getString(1);
				String city=rs.getString(2);
				int id=rs.getInt(3);
				
		    	 System.out.println(id+" "+ name +" "+ city+" ");
		    	 
		     }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
				rs.close();
				stmt.close();
				dbConnection.close();
				
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}

}

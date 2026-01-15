package core.example;
import java.sql.*;

public class StudentCRUD {
	public static void insert (String name,int age,String course) {
		String sqlQuery="Insert into students(name,age,course) values(?,?,?)";
		
		try(Connection con=DBConnection.getConnection();
			PreparedStatement ps=con.prepareStatement(sqlQuery)) {
			
			
			ps.setString(1,name);
			ps.setInt(2,age);
			ps.setString(3,"java");
			ps.executeUpdate();
			System.out.println("Student add");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void update(int id,String name) {
		String sqlQuery="Update students SET name=? where id=?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sqlQuery)){
			ps.setString(1, name);
			ps.setInt(2, id);
			ps.executeUpdate();
			System.out.println("Update Succesfully");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void Delete(int id) {
		String sqlQuery="Delete From students where id=?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sqlQuery)){
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Deleted succesfully");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void SelectAll() {
		String sqlQuery="Select * from students";
		try(Connection con=DBConnection.getConnection();
				Statement ss=con.prepareStatement(sqlQuery)){
			ResultSet rs=ss.executeQuery(sqlQuery);
			while(rs.next()) {
				System.out.println(
	                    rs.getInt("id") + " " +
	                    rs.getString("name") + " " +
	                    rs.getInt("age") + " " +
	                    rs.getString("course")
	                );
			}
			System.out.println("succesfully");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

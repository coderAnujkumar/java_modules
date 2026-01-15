package example.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao implements DaoInterface {
	public boolean insert(Employee emp) {
		String sql = "INSERT INTO EMPLOYEE (EMPID, NAME, DEPT, SALARY) VALUES (?, ?, ?, ?)";

		 try (Connection con = JdbcUtils.getConnection();
	             PreparedStatement pst = con.prepareStatement(sql)) {
			 int empid=emp.getEmpId();
			 String name=emp.getName();
			 String dept=emp.getDept();
			 double sal=emp.getSalary();
			 pst.setInt(1,empid);
			 pst.setString(2, name);
			 pst.setNString(3, dept);
			 pst.setDouble(4, sal);
			 
			  return pst.executeUpdate() > 0;
			 
		 }
		 catch(Exception e) {
			 e.printStackTrace();
		 }
		return false;
		
	}

	public boolean update(Employee emp) {
		// TODO Auto-generated method stub
		String sql="update Employee set NAME=?,DEPT=?,SALARY=? WHERE EMPID=? ";
		try(Connection con=JdbcUtils.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			int empid=emp.getEmpId();
			 String name=emp.getName();
			 String dept=emp.getDept();
			 double sal=emp.getSalary();
			 pst.setInt(4,empid);
			 pst.setString(1, name);
			 pst.setString(2, dept);
			 pst.setDouble(3, sal);
			 return pst.executeUpdate()>0;
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return false;
	}

	public Employee get(int empid) {
		// TODO Auto-generated method stub
		String sql="Select EMPID,NAME,DEPT,SALARY from EMPLOYEE  where EMPID=?";
		Employee emp=null;
		try(Connection con=JdbcUtils.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setInt(1, empid);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
			emp=new Employee(
					rs.getInt("EMPID"),
					rs.getString("NAME"),
					rs.getString("DEPT"),
					rs.getDouble("SALARY")
					);	
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return emp;
	}

	
	public List<Employee> getAll() {
		List<Employee> list= new ArrayList<>();
		String sql="Select * from EMPLOYEE";
		try(Connection con=JdbcUtils.getConnection();
				Statement st=con.createStatement();
				ResultSet rs=st.executeQuery(sql);){
			while(rs.next()) {
				 Employee emp = new Employee(
	                        rs.getInt("EMPID"),
	                        rs.getString("NAME"),
	                        rs.getString("DEPT"),
	                        rs.getDouble("SALARY")
	                );
				 list.add(emp);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return list;
	}

	public boolean delete(int id) {
		// TODO Auto-generated method stub
		String sql="Delete From EMPLOYEE where EMPID=? ";
		try(Connection con=JdbcUtils.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
			pst.setInt(1, id);
			return pst.executeUpdate()>0;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	
}

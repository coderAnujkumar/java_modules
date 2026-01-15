package example.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;

public class StudentDao implements DaoInterface<Student,Integer> {
	@Override
	public Collection <Student> getAll(){
//		this method retries all the records from student table ,
//		Converts them into java objects of Student class and returns 
//		all those objects as collection
		
		Collection<Student> allStudents = new ArrayList<>();
		String sqlQuery = "Select student_name,student_city,student_id From students";
		try(Connection dbConnection = JdbcUtils.getConnection();
				Statement stmt = dbConnection.createStatement();
				ResultSet rs = stmt.executeQuery(sqlQuery)){
			while(rs.next()) {
				String name = rs.getString(1);//Column index 
				String city = rs.getString(2);
				int ID = rs.getInt(3);
				Student studentObj = new Student(ID, name ,city);
				allStudents.add(studentObj);
				}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		return allStudents;
	}

	@Override
	public Student getOne(Integer id) {
		// TODO Auto-generated method stub
//		This method accepts an integer value indiating Student ID and 
//		returns the student object matching with that ID 
//		If the id is non existinf it return null.
		Student foundStudent=null;
		String sqlQuery = "Select student_name,student_city,student_id From students where student_id=?";
		try(
		        Connection dbConnection = JdbcUtils.getConnection();
		        PreparedStatement pstmt = dbConnection.prepareStatement(sqlQuery);
		    ) {
		        pstmt.setInt(1, id);
		        ResultSet rs = pstmt.executeQuery();

		        if (rs.next()) {
		            int studentId = rs.getInt("student_id");
		            String name = rs.getString("student_name");
		            String city = rs.getString("student_city");

		            foundStudent = new Student(studentId, name, city);
		        }
		      } catch (Exception e) {
		            e.printStackTrace();
		        }
		return foundStudent;
	}
	@Override
	public void create(Student studentObj) {
		// TODO Auto-generated method stub
		
		 String sqlQuery="insert into students values(?,?,?)";
		 try(
			        Connection dbConnection = JdbcUtils.getConnection();
			        PreparedStatement pstmt = dbConnection.prepareStatement(sqlQuery);
			    ) {
			 // fatching the value from student object 
			 int id= studentObj.getStudentid();
			 String name= studentObj.getName();
			 String city=studentObj.getCity();
			 //Substitute these values in place of ?
			 pstmt.setInt(1, id);
			 pstmt.setString(2, name);
			 pstmt.setString(3, city);
			 
			 //
			 int count=pstmt.executeUpdate();
			 System.out.println(count+"record Inserted");
		 }catch(Exception e) {
			 e.printStackTrace();
	}
		
	}

	@Override
	public void Update(Student modifiedStudentObj) {
		// TODO Auto-generated method stub
		//this method receives modified state of the Student object and reflects that state back to DB to complete the Update Operation
		String sqlQuery = "Update Students set student_name=?,student_city=? where student_id=?";
		try(
		        Connection dbConnection = JdbcUtils.getConnection();
		        PreparedStatement pstmt = dbConnection.prepareStatement(sqlQuery);
		    ) {
		 // fatching the value from student object 
		 int id= modifiedStudentObj.getStudentid();
		 String name= modifiedStudentObj.getName();
		 String city=modifiedStudentObj.getCity();
		 //Substitute these values in place of ?
		 pstmt.setInt(3, id);
		 pstmt.setString(1, name);
		 pstmt.setString(2, city);
		 int count=pstmt.executeUpdate();
		 System.out.println(count+"record update");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}

	@Override
	public void Delete(Integer studentId) {
		// TODO Auto-generated method stub
		// this method accept id of the student and deletes the relevant record from the Db table
		String sqlQuery="delete from student where student_id=?";
		try(
		        Connection dbConnection = JdbcUtils.getConnection();
		        PreparedStatement pstmt = dbConnection.prepareStatement(sqlQuery);
		    ) {
			pstmt.setInt(1, studentId);
			int count=pstmt.executeUpdate();
			if(count!=0) {
				System.out.println(count+"record deleted");
				
			}
			else {
				System.out.println("student with given Id does not exist.");
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}

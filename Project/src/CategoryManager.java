import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class CategoryManager {
    Connection conn=DatabaseConnection.getConnection();
    Scanner sc=new  Scanner(System.in);
    public void addNewCategory () throws SQLException{
        System.out.print("Enter category name: ");
        String name = sc.nextLine();

        // check if category already exists
        String checkQuery = "SELECT * FROM categories WHERE name = ?";
        PreparedStatement checkPs = conn.prepareStatement(checkQuery);
        checkPs.setString(1, name);
        ResultSet rs = checkPs.executeQuery();

        if (rs.next()) {
            System.out.println("⚠️ Category already exists!");
            return;
        }

        // insert new category
        String query = "INSERT INTO categories (name) VALUES (?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, name);
        ps.executeUpdate();

        System.out.println("✅ Category added successfully!");
    }
	public void viewCategory() throws SQLException{
		String Query="Select * from categories";
		 Statement st = conn.createStatement();
	     ResultSet rs = st.executeQuery(Query);
	     System.out.println("__________category List_____");
	     while(rs.next()) {
	    	 System.out.println("ID: "+ rs.getInt("id") +" name: "+ rs.getString("name"));
	    	 
	     }
		// TODO Auto-generated method stub
		
	}
	public void exportDataFormcategory() throws SQLException{
		// TODO Auto-generated method stub
		String query="select * from categories";
		Statement st= conn.createStatement();
		ResultSet rs = st.executeQuery(query);
		FileOutputStream fos=null;
		
		try {
			fos=new FileOutputStream("category.txt");

			while(rs.next()) {
				int id=rs.getInt("id");
				String name=rs.getString("name");
				String data=" ID: "+ id +" name: "+name;
				fos.write(data.getBytes());
				 System.out.println("✅ Data exported successfully to category.txt");
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			try {
				fos.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
}

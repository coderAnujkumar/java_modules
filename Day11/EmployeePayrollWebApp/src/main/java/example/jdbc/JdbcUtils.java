package example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcUtils {
	
		 private static final String URL = "jdbc:mysql://localhost:3306/cdac";
		    private static final String USER = "root";
		    private static final String PASS = "@nujkumar26";

		    static {
		        try {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    public static Connection getConnection() {
		        try {
		            return DriverManager.getConnection(URL, USER, PASS);
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		        return null;
		
	}
}

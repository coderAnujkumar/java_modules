
import java.sql.*;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/Javaproject";
    private static final String USER = "root"; 
    private static final String PASSWORD = "@nujkumar26";

    public static Connection getConnection() {
        try {
            //  Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            //  Establish connection
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Database connected successfully!");
            return conn;
        } 
        catch (ClassNotFoundException e) {
            System.out.println(" JDBC Driver not found. Please add MySQL Connector JAR to classpath!");
            e.printStackTrace();
            return null;
        } 
        catch (SQLException e) {
            System.out.println(" Database connection failed!");
            e.printStackTrace();
            return null;
        }
    }
}

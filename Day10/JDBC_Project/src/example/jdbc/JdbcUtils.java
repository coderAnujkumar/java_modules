package example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcUtils {
	public static Connection getConnection() throws SQLException {
		String connectionUrl="jdbc:mysql://localhost:3306/cdac";
		String USER="root";
		String PASSWORD="@nujkumar26";
		Connection dbConnection;
		dbConnection=DriverManager.getConnection(connectionUrl, USER, PASSWORD);
		return dbConnection;
		
	}
}

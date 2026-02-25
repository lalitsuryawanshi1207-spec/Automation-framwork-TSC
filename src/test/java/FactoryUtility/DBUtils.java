package FactoryUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class DBUtils {
	private static ThreadLocal<Connection> connection = new ThreadLocal<>();
	
	private static final String URL= System.getProperty("Db-url");
	private static final String USER= System.getProperty("username");
	private static final String PASS= System.getProperty("username");
	
	public static void createConnection() throws SQLException {
		java.sql.Connection con = DriverManager.getConnection(URL,USER,PASS);
		connection.set(con);
		
	}

}

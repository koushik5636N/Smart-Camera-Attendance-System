package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConnectionProvider {
    
    private static final String DB_NAME = "attendanceJframebd";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "Koushik1!";
        
    public static Connection getCon() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connect to MySQL server (without database specified)
            con = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            
            // Check if the database exists; if not, create it
            if (!databaseExists(con, DB_NAME)) {
                createDatabase(con, DB_NAME);
            }
            
            // Close the initial connection and reconnect to the specific database
            con.close();
            con = DriverManager.getConnection(DB_URL + DB_NAME, DB_USERNAME, DB_PASSWORD);
            return con;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
        
    private static boolean databaseExists(Connection con, String dbName) throws Exception {
        Statement stmt = con.createStatement();
        boolean exists = stmt.executeQuery("SHOW DATABASES LIKE '" + dbName + "'").next();
        stmt.close();
        return exists;
    }

    private static void createDatabase(Connection con, String dbName) throws Exception {
        Statement stmt = con.createStatement();
        stmt.executeUpdate("CREATE DATABASE " + dbName);
        System.out.println("Database '" + dbName + "' created successfully.");
        stmt.close();
    }
}

package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class to handle the connection to the MySQL database.
 * This class uses JDBC to establish a connection to the 'competitiondb' 
 * database running on the local server.
 * * @author Pritija Ghising
 * @version 1.0
 */

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/competitiondb";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null; 
        }
    }
}
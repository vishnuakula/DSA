package myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/dbconnection";
    private static final String USER = "vish";
    
    public static Connection connect(String password) throws SQLException {
        return DriverManager.getConnection(URL, USER, password);
    }
}

package myjdbc;

import java.sql.Connection;
import java.sql.SQLException;

public class LogicforDbConnection {

    public boolean tryLogin(String password) {
        try {
            Connection conn = JdbcConnection.connect(password);
            System.out.println("JDBC Connected Successfully!");
            conn.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Password Incorrect!");
            return false;
        }
    }
}

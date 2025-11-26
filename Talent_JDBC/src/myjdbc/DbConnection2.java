package myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbConnection2 {

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/tsb70";
        String user = "root";
        String password = "root";

        String createTableSQL =
                "CREATE TABLE IF NOT EXISTS employees (" +
                "id INT PRIMARY KEY AUTO_INCREMENT, " +
                "name VARCHAR(100) NOT NULL, " +
                "position VARCHAR(100), " +
                "salary DECIMAL(10,2)" +
                ");";

        try (
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement smt = conn.createStatement()
        ) {

            smt.executeUpdate(createTableSQL);
            System.out.println("Table Created Successfully");

        } catch (SQLException e) {
            System.out.println("Connection Lost");
            e.printStackTrace();
        }
    }
}

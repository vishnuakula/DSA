package myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBconnection3 {

	public static void main(String[] args) throws SQLException {
		String insertSQL = "insert into employees(name,position,salary) values" + "(?,?,?)";
		String url = "jdbc:mysql://localhost:3306/tsb70";
		String user = "root";
		String password = "root";
		try(Connection con = DriverManager.getConnection(url,user,password)){
			PreparedStatement pstmt = con.prepareStatement(insertSQL);
			
			pstmt.setString(1, "Vishnu");
			pstmt.setString(2, "DEv");
			pstmt.setBigDecimal(3, new java.math.BigDecimal("85000.00"));
			
			int round = pstmt.executeUpdate();
			System.out.println("Row Added: "+round);
			}catch(SQLException e) {
				System.out.println("Connection Failed");
				e.printStackTrace();
			}
	}

}

package myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DB_connection {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/classicmodels";
		String user = "root";
		String password = "root";
		String qua = "Select * from customers";
		try {
			Connection conn = DriverManager.getConnection(url,user,password);
			System.out.println("Connection Establised");
			Statement smt = conn.createStatement();
			ResultSet rs = smt.executeQuery(qua);
			var meta = rs.getMetaData();
			int count = meta.getColumnCount();
			for(int i = 1; i<=count;i++) {
				System.out.printf("%-25s",meta.getColumnName(i));
			}
			while(rs.next()) {
				for(int i =1; i<count; i++) {
					System.out.printf("%-25s",rs.getString(i));
				}
				System.out.println();
			}
			conn.close();
		}catch(SQLException e) {
			System.out.println("Connection Failed");
			e.printStackTrace();
		}

	}

}

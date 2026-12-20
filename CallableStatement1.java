package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CallableStatement1 {

	public static void main(String[] args) {
		

		String url = "jdbc:mysql://localhost:3306/StudentDB2";
		String username ="root";
		String password ="envI#2006";
		
		try {
			 Connection con = DriverManager.getConnection(url, username, password);
			 CallableStatement cs = con.prepareCall("{CALL insert_student(?,?,?,?)}");
			 cs.setInt(1, 201);
			 cs.setString(2, "sabiya");
			 cs.setInt(3, 37);
			 cs.setString(4, "keela karai");
			 cs.executeUpdate();
			 System.out.println("inserted a new student");
			
		}
		catch(SQLException e) {
		e.printStackTrace();
		}

	}

}

package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CallableStatement2 {

	public static void main(String[] args) {
		

		String url = "jdbc:mysql://localhost:3306/StudentDB2";
		String username ="root";
		String password ="envI#2006";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			CallableStatement cs = con.prepareCall("{CALL update_marks(?,?)}");
			
			cs.setInt(1, 201);
			cs.setInt(2,99);
			cs.execute();
			System.out.println("updated sucessfully");
			
		}
		catch(SQLException e) {
			e.printStackTrace();
			}
		
		}

	}



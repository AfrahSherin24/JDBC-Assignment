package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCPreparedStatement2 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id: ");
		int id = sc.nextInt();
		
		String url = "jdbc:mysql://localhost:3306/StudentDB2";
		String username ="root";
		String password ="envI#2006";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			PreparedStatement ps = con.prepareStatement("SELECT * FROM Student WHERE id=?");
			ps.setInt(1, id);
			
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println("id:" + rs.getInt("id"));
				System.out.println("name:" + rs.getString("name"));
				System.out.println("marks:" + rs.getInt("marks"));
				System.out.println("city:" + rs.getString("city"));
			}else {
				System.out.println("id not found");
			}
			
		}
		catch(SQLException e) {
		e.printStackTrace();
		}

	}

}

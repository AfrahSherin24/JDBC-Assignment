package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCPreparedStatement3 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("enter city: ");
		String city = sc.nextLine();
		
		String url = "jdbc:mysql://localhost:3306/StudentDB2";
		String username ="root";
		String password ="envI#2006";

		try {
			Connection con = DriverManager.getConnection(url,username,password);
			PreparedStatement ps = con.prepareStatement("SELECT * FROM Student WHERE city=?");
			ps.setString(1, city);
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt("id"));
				System.out.println(rs.getString("name"));
				System.out.println(rs.getInt("marks"));
				System.out.println(rs.getString("city"));
				
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}

}

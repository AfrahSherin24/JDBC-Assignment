package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.PreparedStatement;

public class JDBCPreparedStatement1 {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("enter id: ");
		int id = sc.nextInt();
		
		Scanner sc2 = new Scanner(System.in);
		System.out.println("enter mark: ");
		int mark = sc2.nextInt();
		
		String url = "jdbc:mysql://localhost:3306/StudentDB2";
		String username ="root";
		String password ="envI#2006";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			PreparedStatement ps = con.prepareStatement("UPDATE Student SET marks=? WHERE id=?");
			ps.setInt(1, mark);
			ps.setInt(2, id);
			
			int rows = ps.executeUpdate();
			
			
		if(rows>0) {
			System.out.println("mark updated");
		}else {
			System.out.println("id not found");
		}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}

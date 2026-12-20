package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JDBCPreparedStatement {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("enter id: ");
		int id = sc.nextInt();
		
		Scanner sc1 = new Scanner(System.in);
		System.out.println("enter name: ");
		String name = sc1.nextLine();
		
		Scanner sc2 = new Scanner(System.in);
		System.out.println("enter mark: ");
		int mark = sc2.nextInt();
		
		Scanner sc3 = new Scanner(System.in);
		System.out.println("enter city: ");
		String city = sc3.nextLine();
		
		String url = "jdbc:mysql://localhost:3306/StudentDB2";
		String username ="root";
		String password ="envI#2006";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			PreparedStatement ps = con.prepareStatement("INSERT INTO Student VALUES(?,?,?,?)");
			ps.setInt(1,id);
			ps.setString(2,name);
			ps.setInt(3,mark);
			ps.setString(4,city);
			ps.executeUpdate();
			System.out.println("inserted sucessfully");
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		

	}

}

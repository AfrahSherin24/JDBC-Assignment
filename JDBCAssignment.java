package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCAssignment {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/StudentDB2";
		String username ="root";
		String password ="envI#2006";
		
		try {
			Connection con = DriverManager.getConnection(url,username,password);
			Statement st = con.createStatement();
			
//			//create table
			st.executeUpdate("CREATE TABLE Student(id INT PRIMARY KEY, name VARCHAR(20), marks INT,city VARCHAR(15))");
			System.out.println("Table Student created Sucessfully");
//			
//			//insert
			st.executeUpdate("INSERT INTO Student VALUES(101,'sherin',87,'chennai')");
			st.executeUpdate("INSERT INTO Student VALUES(102,'manish',97,'chennai')");
			st.executeUpdate("INSERT INTO Student VALUES(103,'maseeha',99,'andhaman')");
			System.out.println("data inserted Sucessfully");
			
			//display all records
			ResultSet rs = st.executeQuery("SELECT * FROM Student");
			while(rs.next()) {
				System.out.println(rs.getInt("id"));
				System.out.println(rs.getString("name"));
				System.out.println(rs.getInt("marks"));
				System.out.println(rs.getString("city"));
				System.out.println("all records displayed successfully");
			}
			
			//update
			st.executeUpdate("UPDATE Student SET marks = 87 WHERE name ='maseeha'");
			System.out.println("updated successfully");
			
			//delete
			st.executeUpdate("DELETE FROM Student WHERE id=103");
			System.out.println("deletedsuccessfully");
			
			//display who scored above 80
			ResultSet rs1 = st.executeQuery("SELECT * FROM Student WHERE marks > 80");
			while(rs1.next()) {
				System.out.println(rs1.getInt("id"));
				System.out.println(rs1.getString("name"));
				System.out.println(rs1.getInt("marks"));
				System.out.println(rs1.getString("city"));
				System.out.println("marks above 80 displayed successfully");
			}
			
			
			con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}

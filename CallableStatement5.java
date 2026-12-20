
package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class CallableStatement5 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/StudentDB2";
        String username = "root";
        String password = "envI#2006";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            CallableStatement cs =
                con.prepareCall("{CALL get_marks(?,?)}");

            cs.setInt(1, 1);

            cs.registerOutParameter(2, Types.INTEGER);

            cs.execute();

            int marks = cs.getInt(2);

            System.out.println("Student Marks: " + marks);

            cs.close();
            con.close();

        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}

package com.JDBC.Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class JDBCExample1 {

	public static void main(String[] args) {
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch68","root","root");
			
//			Statement st=con.createStatement();		
//			int n=st.executeUpdate("insert into student1 values(1,'RK',100)");
			
			PreparedStatement ps=con.prepareStatement("insert into student1 values(?,?,?)");
			ps.setInt(1, 2);
			ps.setString(2, "LK");
			ps.setInt(3, 100);
			int n=ps.executeUpdate();
			
			System.out.println(n+"rows affected");
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		}
	}
}

package com.Exception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Data {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		//Step 1: Loading Driver Class
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Step 2: Connection to Driver Manager Class
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch68", "root", "root");
		
		//Step 3: Statements Creation to send SQL queries to database
		Statement s = con.createStatement();

		String sql = "Select * from emp";
		
		//Step 4: ResultSet to Execute sql qeuries
		ResultSet rs = s.executeQuery(sql);
		while (rs.next()) {
		//('7369','SMITH','CLERK','7902','1980-12-17','800.00',NULL,'20')
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4) + " "
					+ rs.getDate(5) + " " + rs.getInt(6) + " " + rs.getInt(7) + " " + rs.getInt(8));
		}
		//Step 5:Closing Connection		
		
	}
}

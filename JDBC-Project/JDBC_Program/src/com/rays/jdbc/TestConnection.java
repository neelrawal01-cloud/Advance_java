package com.rays.jdbc;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;

public class TestConnection {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");

//	System.out.println("cooncetion: " +conn.getCatalog());

		Statement smt = conn.createStatement();

		ResultSet rs = smt.executeQuery("select * from employee");
		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("name"));
			System.out.println(rs.getString("company"));
			System.out.println(rs.getInt("salary"));
			
			System.out.println("------------");

		}
	}
}

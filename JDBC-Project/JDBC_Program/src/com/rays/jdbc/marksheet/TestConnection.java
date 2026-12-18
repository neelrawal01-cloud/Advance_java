package com.rays.jdbc.marksheet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

		Statement smt = con.createStatement();

		ResultSet rs = smt.executeQuery("select * from marksheet");

		while (rs.next()) {
			System.out.println(rs.getInt("rollno"));
			System.out.println(rs.getString("name"));
			System.out.println(rs.getInt("chemistry"));
			System.out.println(rs.getInt("physics"));
			System.out.println(rs.getInt("maths"));
           System.out.println("------");
		}

	}
}

package com.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDelete {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");
		System.out.println("cooncetion: " + conn.getCatalog());
		Statement smt = conn.createStatement();
		int j = smt.executeUpdate("delete from employee where id = 5");
		System.out.println("no of query affected : " + j);
	}
}

package com.rays.jdbc.st_user;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestUpdate {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");
		System.out.println("cooncetion: " + conn.getCatalog());
		Statement smt = conn.createStatement();

		int t = smt.executeUpdate("update st_user set firstname = 'ram' where id = 3");
		System.out.println("no of query affected: " + t);
	}
}

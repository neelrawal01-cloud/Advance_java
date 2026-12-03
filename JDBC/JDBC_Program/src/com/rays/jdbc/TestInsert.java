package com.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection conn = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");
		Statement smt = conn.createStatement();

		int i = smt.executeUpdate("insert into employee values (21,'Mohan','TCS',50000,3)");
		System.out.println("record inserts succesfully: row affected: " + i);

	}
}

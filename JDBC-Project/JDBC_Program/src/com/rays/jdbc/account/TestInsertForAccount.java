package com.rays.jdbc.account;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsertForAccount {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");

		Statement smt = con.createStatement();

		int i = smt.executeUpdate("insert into account values (16,'sham',30000,6000)");
		System.out.println("rows affected: " + i);

	}
}

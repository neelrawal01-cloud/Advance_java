package com.rays.jdbc.account;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestUpdateForAccount {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");

		Statement smt = con.createStatement();

		int j = smt.executeUpdate("update account set name = 'Pranjal' where id = 5");
		System.out.println("rows affted: " + j);

	}
}

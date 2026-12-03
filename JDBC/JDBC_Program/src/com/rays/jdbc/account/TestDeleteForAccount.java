package com.rays.jdbc.account;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDeleteForAccount {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");
		Statement smt = con.createStatement();

		int t = smt.executeUpdate("delete  from account where name = 'Priya' ");
		System.out.println("rows affected: " + t);

	}
}

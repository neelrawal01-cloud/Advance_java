package com.rays.jdbc.account;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestAccount {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");
		System.out.println("connection: " + conn.getCatalog());
		Statement smt = conn.createStatement();
		ResultSet rs = smt.executeQuery("select * from account");
		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("name"));
			System.out.println(rs.getInt("paid_emi"));
			System.out.println(rs.getInt("total_emi"));
			System.out.println("------");
		}

	}
}

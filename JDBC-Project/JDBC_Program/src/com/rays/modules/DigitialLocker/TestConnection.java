package com.rays.modules.DigitialLocker;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
		System.out.println("connection: " + con.getCatalog());
		Statement smt = con.createStatement();
		ResultSet rs = smt.executeQuery("select * from DigitalLocker ");
		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("lockerCode"));
			System.out.println(rs.getDouble("monthlyRent"));
			System.out.println(rs.getString("LockerSize"));
			System.out.println(rs.getString("branchName"));
			System.out.println(rs.getString("monthlyRent"));
		}

	}
}

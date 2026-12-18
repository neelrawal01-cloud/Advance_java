package com.rays.modules.LostAndFound;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestUpdate {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

		Statement smt = con.createStatement();

		int t = smt.executeUpdate("update LostAndFound set itemColor = 'Red' where id = 5");

	}
}

package com.rays.modules.VendingMachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDelete {
	public static void main(String[] args) throws Exception {
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
		System.out.println("connection: " + con.getCatalog());
		Statement smt = con.createStatement();

		int t = smt.executeUpdate("delete  from VendingMachine where id = 5 ");

	}
}

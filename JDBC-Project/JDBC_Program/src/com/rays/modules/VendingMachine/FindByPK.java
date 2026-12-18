package com.rays.modules.VendingMachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FindByPK {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

		Statement smt = con.createStatement();

		ResultSet rs = smt.executeQuery("select * from VendingMachine where id = 3");

		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getInt("totalslots"));
			System.out.println(rs.getInt("availableProducts"));
			System.out.println(rs.getString("machineCode"));
			System.out.println(rs.getString("machineLocation"));
			System.out.println(rs.getString("machineStatus"));
		}
	}
}

package com.rays.modules.PlantCare;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDelete {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");

		Statement smt = con.createStatement();
 
		int j = smt.executeUpdate("delete from PlantCareModule where id = 5");

	}
}

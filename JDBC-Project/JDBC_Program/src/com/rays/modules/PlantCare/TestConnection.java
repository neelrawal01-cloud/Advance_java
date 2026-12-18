package com.rays.modules.PlantCare;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");
		System.out.println("connection: " + con.getCatalog());
		Statement smt = con.createStatement();

		ResultSet rs = smt.executeQuery("select * from PlantCareModule");
		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("plantName"));
			System.out.println(rs.getString("plantType"));
			System.out.println(rs.getString("sunlightRequirement"));
			System.out.println(rs.getInt("watertingInterval"));
			System.out.println(rs.getDate("purchaseDate"));
			System.out.println("--------------");
		}

	}
}

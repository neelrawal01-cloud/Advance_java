package com.rays.modules.PetAdoption;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

		Statement smt = con.createStatement();
		ResultSet rs = smt.executeQuery("select * from PetAdoption");

		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("petName"));
			System.out.println(rs.getString("petType"));
			System.out.println(rs.getString("breed"));
			System.out.println(rs.getString("adoptionStatus"));
			System.out.println(rs.getInt("age"));
			System.out.println("----");
		}

	}
}

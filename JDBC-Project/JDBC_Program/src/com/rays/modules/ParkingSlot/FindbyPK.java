package com.rays.modules.ParkingSlot;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;



public class FindbyPK {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
		Statement smt = con.createStatement();

		ResultSet rs = smt.executeQuery("select * from ParkingSlot where id = 8");
		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("slotNumber"));
			System.out.println(rs.getDouble("hourlyRate"));
			System.out.println(rs.getString("vehicleType"));
			System.out.println(rs.getString("availabilityStatus"));
			System.out.println(rs.getInt("parkingFloor"));
		}

	}
}

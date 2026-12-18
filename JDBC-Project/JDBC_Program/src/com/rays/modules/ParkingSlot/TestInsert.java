package com.rays.modules.ParkingSlot;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

		Statement smt = con.createStatement();

		int i = smt.executeUpdate("insert into ParkingSlot values 1, 'B1-001', 'Compact', 1, 2.50, 'Available'),\r\n"
				+ "(2, 'B1-002', 'Compact', 1, 2.50, 'Occupied'),\r\n"
				+ "(3, 'B1-003', 'Motorcycle', 1, 1.25, 'Available'),\r\n"
				+ "(4, 'B1-004', 'EV Charging', 1, 4.00, 'Reserved'),\r\n"
				+ "(5, 'B2-001', 'SUV', 2, 3.50, 'Available'),\r\n"
				+ "(6, 'B2-002', 'Sedan', 2, 3.00, 'Occupied'),\r\n"
				+ "(7, 'B2-003', 'Disabled', 2, 2.00, 'Available'),\r\n"
				+ "(8, 'B3-001', 'SUV', 3, 3.50, 'Maintenance'),\r\n"
				+ "(9, 'B3-002', 'Sedan', 3, 3.00, 'Available'),\r\n"
				+ "(10, 'B3-003', 'Truck', 3, 5.00, 'Occupied');");
	}
}

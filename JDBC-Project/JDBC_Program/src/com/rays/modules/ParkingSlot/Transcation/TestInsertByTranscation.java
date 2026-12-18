package com.rays.modules.ParkingSlot.Transcation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestInsertByTranscation {
	public static void main(String[] args) throws Exception {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
			System.out.println("connection: " + con.getCatalog());
			con.setAutoCommit(false);
			Statement smt = con.createStatement();

			int j = smt
					.executeUpdate("insert into ParkingSlot values (11, 'B4-001', 'Compact', 4, 2.50, 'Available') ");
			j = smt.executeUpdate("insert into ParkingSlot values (12, 'B4-002', 'EV Charging', 5, 4.00, 'NotAvailable')");

			con.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();

		} finally {
			con.close();
		}

	}
}

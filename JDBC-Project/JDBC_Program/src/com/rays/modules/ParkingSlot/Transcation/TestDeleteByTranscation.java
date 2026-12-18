package com.rays.modules.ParkingSlot.Transcation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDeleteByTranscation {
	public static void main(String[] args) throws Exception {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
			System.out.println("connection: " + con.getCatalog());
			con.setAutoCommit(false);
			Statement smt = con.createStatement();

			int j = smt.executeUpdate("delete from ParkingSLot where id = 3");
			j = smt.executeUpdate("delete from ParkingSLot where id = 5");

		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();

		}

	}
}

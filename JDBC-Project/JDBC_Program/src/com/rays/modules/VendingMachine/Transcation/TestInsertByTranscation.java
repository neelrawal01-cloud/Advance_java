package com.rays.modules.VendingMachine.Transcation;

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
			con.setAutoCommit(false);
			Statement smt = con.createStatement();
			int j = smt.executeUpdate(
					"insert into VendingMachine values (11, 'VM-IND-011', 'Palasia Square, Commercial Tower Ground Floor', 35, 27, 'ACTIVE') ");
			j = smt.executeUpdate(
					"insert into VendingMachine values (12, 'VM-IND-012', 'Meghdoot Garden, Main Entrance Plaza', 28, 3, 'LOW_STOCK') ");
			con.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}
	}
}

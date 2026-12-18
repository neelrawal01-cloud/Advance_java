package com.rays.modules.VendingMachine.Transcation;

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
			con.setAutoCommit(false);
			Statement smt = con.createStatement();
			int t = smt.executeUpdate("delete from VendingMachine where id = 9");
			t = smt.executeUpdate("delete from VendingMachine where id = 2");
		   con.commit();
		} 
		catch (SQLException e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}
	}
}

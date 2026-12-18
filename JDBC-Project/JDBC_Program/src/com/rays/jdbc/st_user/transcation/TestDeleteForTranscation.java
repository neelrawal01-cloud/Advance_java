package com.rays.jdbc.st_user.transcation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDeleteForTranscation {
	public static void main(String[] args) throws Exception {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
			con.setAutoCommit(false);
			Statement smt = con.createStatement();

			int t = smt.executeUpdate("delete from st_user where id = 1 ");
			t = smt.executeUpdate("delete from st_user where id = 7 ");
			con.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();

		} finally {
			con.close();
		}
	}
}

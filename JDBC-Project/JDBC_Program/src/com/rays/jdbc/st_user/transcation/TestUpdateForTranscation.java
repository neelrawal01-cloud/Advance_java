package com.rays.jdbc.st_user.transcation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestUpdateForTranscation {
	public static void main(String[] args) throws Exception {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
			con.setAutoCommit(false);
			Statement smt = con.createStatement();

			int j = smt.executeUpdate("update st_user set firstname = 'rahul' where id = 9 ");
			j = smt.executeUpdate("update st_user set firstname = 'rohan' where id = 2 ");
			con.commit();

		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();

		} finally {
			con.close();
		}

	}
}

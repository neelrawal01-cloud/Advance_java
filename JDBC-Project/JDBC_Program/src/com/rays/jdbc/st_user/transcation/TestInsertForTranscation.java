package com.rays.jdbc.st_user.transcation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestInsertForTranscation {
	public static void main(String[] args) throws Exception {
		Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

			con.setAutoCommit(false);

			Statement smt = con.createStatement();
			int i = smt.executeUpdate(
					"insert into st_user values(11,'ram','sharma','ram@gmail.com','ram35','2000-06-15') ");
			i = smt.executeUpdate(
					" insert into st_user values(12,'uday','singh','uday@gmail.com','uday35','2001-06-15') ");
			con.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}

	}
}

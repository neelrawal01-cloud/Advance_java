package com.rays.modules.DigitialLocker.Transcation;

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
      int i =  smt.executeUpdate("delete  from DigitalLocker where id = 9");
      i =  smt.executeUpdate("delete  from DigitalLocker where id = 6");
	} catch(SQLException e) {
		e.printStackTrace();
		con.rollback();
	} finally {
		con.close();
	}
}
}

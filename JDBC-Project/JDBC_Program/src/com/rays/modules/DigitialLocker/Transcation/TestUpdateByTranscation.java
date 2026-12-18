package com.rays.modules.DigitialLocker.Transcation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestUpdateByTranscation {
public static void main(String[] args) throws Exception {
	Connection con = null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	    con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
		System.out.println("connection: " + con.getCatalog());
		con.setAutoCommit(false);
		Statement smt = con.createStatement();
		 int t = smt.executeUpdate("update DigitalLocker set LockerSize = 50 where id = 5"); 
		 t = smt.executeUpdate("update DigitalLocker set LockerSize = 70 where id = 4"); 
	} catch(SQLException e) {
		e.printStackTrace();
		con.rollback();
	} finally {
		con.close();
	}
}
}

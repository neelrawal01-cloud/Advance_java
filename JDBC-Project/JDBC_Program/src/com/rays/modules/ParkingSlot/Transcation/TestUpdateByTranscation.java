package com.rays.modules.ParkingSlot.Transcation;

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
		Statement smt =con.createStatement();
		 int t = smt.executeUpdate("update ParkingSlot set slotNumber = 'B1-004' where id = 5");
		 t = smt.executeUpdate("update ParkingSlot set slotNumber = 'B1-007' where id = 7");
		
	} catch(SQLException e) {
		e.printStackTrace();
		con.rollback();
		
	} finally {
		con.close();
	}
	
	
	
	
}
}

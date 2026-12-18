package com.rays.modules.DigitialLocker.Transcation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestInsertbyTranscation {
public static void main(String[] args) throws Exception {
	Connection con = null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	    con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
		System.out.println("connection: " + con.getCatalog());
		con.setAutoCommit(false);
		Statement smt = con.createStatement();
	    int i = smt.executeUpdate("insert into DigitalLocker values (11, 'DL-IND-011', 'Small', 'Scheme 54 Branch', 250.00, 'Available') ");
	    i = smt.executeUpdate("insert into DigitalLocker values (12, 'DL-IND-012', 'Extra Large', 'Scheme 54 Branch', 1200.00, 'Occupied') ");
	 con.commit();
	} catch(SQLException e) {
		e.printStackTrace();
		con.rollback();
	} finally {
		con.close();
	}
     

}
}

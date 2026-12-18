package com.rays.modules.DigitialLocker;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
public static void main(String[] args) throws Exception {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
	System.out.println("connection: " + con.getCatalog());
	Statement smt = con.createStatement();
  
   int i = smt.executeUpdate("insert into DigitalLocker values (1, 'DL-IND-001', 'Small', 'Vijay Nagar Branch', 250.00, 'Available'),\r\n"
   		+ "(2, 'DL-IND-002', 'Medium', 'Vijay Nagar Branch', 450.00, 'Occupied'),\r\n"
   		+ "(3, 'DL-IND-003', 'Large', 'MG Road Branch', 800.00, 'Available'),\r\n"
   		+ "(4, 'DL-IND-004', 'Small', 'MG Road Branch', 250.00, 'Occupied'),\r\n"
   		+ "(5, 'DL-IND-005', 'Extra Large', 'Palasia Branch', 1200.00, 'Maintenance'),\r\n"
   		+ "(6, 'DL-IND-006', 'Medium', 'Palasia Branch', 450.00, 'Available'),\r\n"
   		+ "(7, 'DL-IND-007', 'Large', 'Bhawarkua Branch', 800.00, 'Occupied'),\r\n"
   		+ "(8, 'DL-IND-008', 'Small', 'Bhawarkua Branch', 250.00, 'Reserved'),\r\n"
   		+ "(9, 'DL-IND-009', 'Medium', 'Rajwada Branch', 450.00, 'Occupied'),\r\n"
   		+ "(10, 'DL-IND-010', 'Large', 'Rajwada Branch', 800.00, 'Available')");     


}
}

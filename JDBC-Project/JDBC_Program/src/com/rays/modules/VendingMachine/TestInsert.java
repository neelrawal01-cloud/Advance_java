package com.rays.modules.VendingMachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
public static void main(String[] args) throws Exception {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

	Statement smt = con.createStatement();
 
	 int i = smt.executeUpdate("insert into VendingMachine values (1, 'VM-IND-001', 'Vijay Nagar Square, Main Concourse', 40, 34, 'ACTIVE'),\r\n"
	 		+ "(2, 'VM-IND-002', 'Rajwada Palace, East Visitor Gate', 30, 28, 'ACTIVE'),\r\n"
	 		+ "(3, 'VM-IND-003', ' Indore Airport, Domestic Departure Hall', 50, 12, 'LOW_STOCK'),\r\n"
	 		+ "(4, 'VM-IND-004', 'Brilliant Convention Centre, Lobby Level 1', 45, 45, 'ACTIVE'),\r\n"
	 		+ "(5, 'VM-IND-005', 'Crystal IT Park, Building B Cafeteria', 36, 0, 'OUT_OF_STOCK'),\r\n"
	 		+ "(6, 'VM-IND-006', 'Treasure Island Mall, Food Court West', 48, 39, 'ACTIVE'),\r\n"
	 		+ "(7, 'VM-IND-007', 'Chhappan Dukaan, North Pedestrian Walkway', 24, 5, 'LOW_STOCK'),\r\n"
	 		+ "(8, 'VM-IND-008', 'Bhawar Kuan Bus Stand, Platform 2', 32, 19, 'MAINTENANCE'),\r\n"
	 		+ "(9, 'VM-IND-009', 'Super Corridor Tech Campus, Block C', 40, 31, 'ACTIVE'),\r\n"
	 		+ "(10, 'VM-IND-010', 'Sarafa Bazaar Entrance, South Arcade', 20, 16, 'ACTIVE')");
	
	
	
}
}

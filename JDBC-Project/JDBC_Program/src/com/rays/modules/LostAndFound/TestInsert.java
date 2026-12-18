package com.rays.modules.LostAndFound;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

		Statement smt = con.createStatement();

		int i = smt.executeUpdate(
				"insert into LostAndFound values (1, 'Leather Wallet', 'Brown', 'Central Library - 2nd Floor', '2026-11-12', '9876543210'),\r\n"
						+ "(2, 'Wireless Earbuds', 'White', 'Bus Stop #4 - Main Gate', '2026-11-15', '9823456781'),\r\n"
						+ "(3, 'Laptop Backpack', 'Black', 'Cafeteria - Table 12', '2026-11-18', '9765432109'),\r\n"
						+ "(4, 'Umbrella', 'Navy Blue', 'Lecture Hall B-104', '2026-11-20', '9811223344'),\r\n"
						+ "(5, 'Wristwatch', 'Silver', 'Sports Complex - Locker Room', '2026-11-22', '9900112233'),\r\n"
						+ "(6, 'House Keys', 'Gold', 'North Parking Lot', '2026-11-24', '9845678901'),\r\n"
						+ "(7, 'Water Bottle', 'Green', 'Gymnasium - Treadmill Area', '2026-11-26', '9712345678'),\r\n"
						+ "(8, 'Prescription Glasses', 'Tortoiseshell', 'Auditorium - Row G', '2026-11-28', '9898765432'),\r\n"
						+ "(9, 'Power Bank', 'Gray', 'Student Lounge', '2026-11-30', '9753108642'),\r\n"
						+ "(10, 'Denim Jacket', 'Blue', 'Science Building - Lab 3', '2026-12-01', '9801234567')");

	}
}

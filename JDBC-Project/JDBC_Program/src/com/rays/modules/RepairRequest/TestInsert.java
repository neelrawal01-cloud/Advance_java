package com.rays.modules.RepairRequest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

		System.out.println("connection: " + con.getCatalog());

		Statement smt = con.createStatement();
		int i = smt.executeUpdate(
				"insert into  RepairRequest values (1, 'Galaxy S23', 'Samsung', 'Cracked OLED screen and unresponsive touch', 145.00, 'Completed'),\r\n"
						+ "(2, 'MacBook Air M2', 'Apple', 'Battery drains rapidly and fails to hold charge', 129.00, 'In Progress'),\r\n"
						+ "(3, 'ThinkPad X1 Carbon', 'Lenovo', 'Keyboard keys sticking and spilled coffee damage', 95.50, 'Pending'),\r\n"
						+ "(4, 'Pixel 8 Pro', 'Google', 'USB-C charging port loose and intermittent charging', 65.00, 'Completed'),\r\n"
						+ "(5, 'PlayStation 5', 'Sony', 'Overheating and shutting down during gameplay', 80.00, 'Diagnosing'),\r\n"
						+ "(6, 'Inspiron 15', 'Dell', 'No display output on built-in screen', 110.00, 'Pending'),\r\n"
						+ "(7, 'iPad Air 5th Gen', 'Apple', 'Front camera blurry and Face ID sensor error', 89.00, 'Completed'),\r\n"
						+ "(8, 'ROG Zephyrus G14', 'Asus', 'Cooling fan making loud grinding noise', 55.00, 'In Progress'),\r\n"
						+ "(9, 'Surface Pro 9', 'Microsoft', 'Wi-Fi adapter disconnecting frequently', 75.00, 'Pending'),\r\n"
						+ "(10, 'OnePlus 12', 'OnePlus', 'Rear main camera lens scratched and autofocus lag', 70.00, 'Completed')");

	}
}

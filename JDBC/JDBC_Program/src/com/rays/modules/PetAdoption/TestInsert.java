package com.rays.modules.PetAdoption;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

		Statement smt = con.createStatement();
		int i = smt.executeUpdate(
				"insert into PetAdoption values (1, 'Bella', 'Dog', 'Labrador Retriever', 3, 'Available'),\r\n"
						+ "(2, 'Milo', 'Cat', 'Domestic Shorthair', 2, 'Adopted'),\r\n"
						+ "(3, 'Charlie', 'Dog', 'Beagle', 4, 'Available'),\r\n"
						+ "(4, 'Luna', 'Cat', 'Siamese', 1, 'Pending'),\r\n"
						+ "(5, 'Max', 'Dog', 'German Shepherd', 5, 'Available'),\r\n"
						+ "(6, 'Oliver', 'Cat', 'Maine Coon', 3, 'Adopted'),"
						+ "(7, 'Daisy', 'Rabbit', 'Holland Lop', 1, 'Available'),"
						+ "(8, 'Rocky', 'Dog', 'Boxer', 2, 'Pending'),"
						+ "(9, 'Cleo', 'Cat', 'Persian', 4, 'Available'),"
						+ "(10, 'Coco', 'Bird', 'Cockatiel', 2, 'Adopted'); ");
	}
}

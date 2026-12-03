package com.rays.modules.PlantCare;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");

		Statement smt = con.createStatement();
		int i = smt.executeUpdate(
				"insert into PlantCareModule values(1, 'Rose', 'Flowering', 2, 'Full Sunlight', '2025-01-10') ");
		int j = smt.executeUpdate(
				"insert into PlantCareModule values (2, 'Monstera Deliciosa', 'Tropical Foliage', 7, 'Bright Indirect', '2025-04-02') ");
		int k = smt.executeUpdate(
				"insert into PlantCareModule values (3, 'Fiddle Leaf Fig', 'Indoor Tree', 10, 'Bright Direct to Indirect', '2025-05-11') ");
		int l = smt.executeUpdate(
				"insert into PlantCareModule values (4, 'Peace Lily', 'Flowering Houseplant', 5, 'Low to Medium Indirect', '2025-06-18') ");
		int m = smt.executeUpdate(
				"insert into PlantCareModule values (5, 'Aloe Vera', 'Succulent', 21, 'Bright Direct', '2025-07-09') ");
		int n = smt.executeUpdate(
				"insert into PlantCareModule values (6, 'Pothos', 'Trailing Vine', 7, 'Low to Bright Indirect', '2025-08-22') ");
		int o = smt.executeUpdate(
				"insert into PlantCareModule values (7, 'Spider Plant', 'Foliage', 7, 'Bright Indirect', '2025-09-14') ");

	}
}

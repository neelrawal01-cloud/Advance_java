package com.rays.jdbc.account;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestAggregateForAccount {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/demo", "root", "root");

		Statement smt = con.createStatement();
		ResultSet rs = smt.executeQuery("select sum(total_emi) as total_emi from account");

		while (rs.next()) {
			System.out.println(rs.getInt("total_emi"));
		}
		rs.close();
		ResultSet r1 = smt.executeQuery("select count(*)  from account");
		while (r1.next()) {
			System.out.println(r1.getInt("count(*)"));
		}
		r1.close();
		ResultSet r2 = smt.executeQuery("select avg(paid_emi) from account");
		while (r2.next()) {
			System.out.println(r2.getInt("avg(paid_emi)"));
		}
		r2.close();
	}
}

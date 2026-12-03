package com.rays.jdbc.marksheet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {
public static void main(String[] args) throws Exception {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

	Statement smt = con.createStatement();
	
	int i = smt.executeUpdate("insert into marksheet values (16,'sham',35,67,78) ");
	
	
}
}

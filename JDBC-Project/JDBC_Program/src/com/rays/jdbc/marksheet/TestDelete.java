package com.rays.jdbc.marksheet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestDelete {
public static void main(String[] args) throws Exception {
	
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

	Statement smt = con.createStatement();
	
        int t =  smt.executeUpdate("delete  from marksheet where rollno = 7");
	
}
}

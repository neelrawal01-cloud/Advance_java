package com.rays.jdbc.marksheet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestUpdate {
public static void main(String[] args)  throws Exception {

	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

	Statement smt = con.createStatement();
    int j = smt.executeUpdate("update marksheet set name = 'ram' where rollno = 6 ");
    
}
}

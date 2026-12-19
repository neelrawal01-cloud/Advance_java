package com.rays.jdbc.st_user.callablestatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class TestCallableStatement {
	public static void main(String[] args) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
		
		  CallableStatement cmt = con.prepareCall("{call searchById(?)}");
		  cmt.setInt(1, 6); 
		  
		  ResultSet rs = cmt.executeQuery();
	while(rs.next()) {
		System.out.println(rs.getInt("id"));
		System.out.println(rs.getString("firstName"));
		System.out.println(rs.getString("lastName"));
		System.out.println(rs.getString("login"));
		System.out.println(rs.getString("password"));
		System.out.println(rs.getDate("dob"));
	}
	
	}
}

package com.rays.jdbc.st_user.callablestatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class TestInsert {
public static void main(String[] args) throws Exception {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
    
	  CallableStatement cmt = con.prepareCall("{ call insertValues(?) }");
       cmt.setInt(1, 14);
       
       cmt.executeUpdate();
      
   	
}
}

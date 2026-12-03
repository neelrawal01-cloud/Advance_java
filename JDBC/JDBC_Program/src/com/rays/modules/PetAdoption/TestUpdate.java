package com.rays.modules.PetAdoption;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestUpdate {
public static void main(String[] args) throws Exception {
	Class.forName("com.mysql.cj.jdbc.Driver");

	Connection con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");

	Statement smt = con.createStatement();
	int j =smt.executeUpdate("update PetAdoption set petName = 'Lucy' where id = 5");
}
}

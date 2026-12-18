package com.rays.modules.RepairRequest.prpearedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserModel {
public int add(UserBean bean) throws Exception{
	Connection con = null;
    try {
    	Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
		System.out.println("connection: " + con.getCatalog());
		con.setAutoCommit(false);
		PreparedStatement pmt = con.prepareStatement("insert into RepairRequest values (?,?,?,?,?,?)");
    pmt.setInt(1, bean.getId());
    pmt.setString(2, bean.getDeviceName());
    pmt.setString(3, bean.getProblemDescription());
    pmt.setString(4, bean.getDeviceBrand());
    pmt.setDouble(5, bean.getRepairCost());
    pmt.setString(6, bean.getRepairStatus());
    int i = pmt.executeUpdate();
    con.commit();
    
    } catch (SQLException e) {
    	e.printStackTrace();
       con.rollback();
    } finally {
    	con.close();
    }

 return bean.getId();




}
}

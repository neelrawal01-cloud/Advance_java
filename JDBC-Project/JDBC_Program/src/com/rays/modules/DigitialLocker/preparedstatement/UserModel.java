package com.rays.modules.DigitialLocker.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserModel {

	public int add(UserBean bean) throws Exception {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
			System.out.println("connection: " + con.getCatalog());
			con.setAutoCommit(false);
			PreparedStatement smt = con.prepareStatement("insert into DigitalLocker values(?,?,?,?,?,?)");
			smt.setInt(1, bean.getId());
			smt.setString(2, bean.getLockerCode());
			smt.setString(3, bean.getLockerSize());
			smt.setString(4, bean.getBranchName());
			smt.setDouble(5, bean.getMonthlyRent());
			smt.setString(6, bean.getLockerStatus());
			int i = smt.executeUpdate();
			con.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}
		return bean.getId();
	}

	public int delete(UserBean bean) throws Exception {
		Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localHost:3306/modules", "root", "root");
			System.out.println("connection: " + con.getCatalog());
			con.setAutoCommit(false);
			PreparedStatement smtt = con.prepareStatement("delete from DigitalLocker where id = ? ");
			smtt.setInt(1, bean.getId());
			int j = smtt.executeUpdate();
			con.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}
		return bean.getId();
	}

	public int update(UserBean bean) throws Exception {
		Connection connn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connn = DriverManager.getConnection("jdbc:mysql://localhost:3306/modules", "root", "root");
			connn.setAutoCommit(false);
			PreparedStatement pmtt = connn.prepareStatement("update DigitalLocker set monthlyrent = ? where id = ? ");
			pmtt.setDouble(1, bean.getMonthlyRent());
			pmtt.setInt(2, bean.getId());
             int t = pmtt.executeUpdate();
             connn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			connn.rollback();
		} finally {
			connn.close();
		}
         return bean.getId();
	}
}

package com.rays.jdbc.marksheet.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserModel {
	public UserBean findByRollno(int rollno) throws Exception {
		Connection con = null;
		UserBean bean = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

			PreparedStatement pmt = con.prepareStatement("select * from marksheet where rollno = ?");
			pmt.setInt(1, rollno);

			ResultSet rs = pmt.executeQuery();
			while (rs.next()) {
				bean = new UserBean();
				bean.setRollno(rs.getInt("rollno"));
				bean.setName(rs.getString("name"));
				bean.setChemistry(rs.getInt("Chemistry"));
				bean.setMaths(rs.getInt("maths"));
				bean.setPhysics(rs.getInt("physics"));

			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			con.close();
		}

		return bean;
	}
}

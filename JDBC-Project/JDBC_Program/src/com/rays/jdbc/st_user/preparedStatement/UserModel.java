package com.rays.jdbc.st_user.preparedStatement;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.rays.jdbc.st_user.util.JDBCDataSource;

public class UserModel {
	public int add(UserBean bean) throws Exception {
		Connection con = null;

		try {
			
			con = JDBCDataSource.getConnection();
			con.setAutoCommit(false);

			PreparedStatement pmt = con.prepareStatement("insert into st_user values(?,?,?,?,?,?)");
			pmt.setInt(1, bean.getId());
			pmt.setString(2, bean.getFirstName());
			pmt.setString(3, bean.getLastName());
			pmt.setString(4, bean.getLogin());
			pmt.setString(5, bean.getPassword());
			pmt.setDate(6, new Date(bean.getDob().getTime()));

			int i = pmt.executeUpdate();
			con.commit();
			System.out.println("record inserted successfully row affected: " + i);

		} catch (SQLException e) {
			e.printStackTrace();
			JDBCDataSource.trunRollBack(con);
		} finally {
			JDBCDataSource.closeConnection(con);

		}
		return bean.getId();
	}

	public int delete(UserBean bean) throws Exception {

		Connection conn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
			conn.setAutoCommit(false);
			PreparedStatement pmst = conn.prepareStatement(" delete from st_user where id = ? ");
			// pmst.setString(1, bean.getFirstName());
			pmst.setInt(1, bean.getId());
			int j = pmst.executeUpdate();
			conn.commit();
			System.out.println("record deleted successfully row affected: " + j);
		} catch (SQLException e) {
			e.printStackTrace();
			conn.rollback();
		} finally {
			conn.close();

		}
		return bean.getId();

	}

	public int update(UserBean bean) throws Exception {

		Connection connn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
			connn.setAutoCommit(false);
			PreparedStatement smt = connn.prepareStatement("update st_user set firstname = ? where id = ? ");
			smt.setString(1, bean.getFirstName());
			smt.setInt(2, bean.getId());
			int t = smt.executeUpdate();

			connn.commit();
		} catch (SQLException e) {
			e.printStackTrace();
			connn.rollback();

		} finally {
			connn.close();
		}
		return bean.getId();

	}

	public UserBean findByPk(int id) throws Exception {
		Connection con = null;
		UserBean bean = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
			PreparedStatement pmt = con.prepareStatement("select * from st_user where id = ?");

			pmt.setInt(1, id);
			ResultSet rs = pmt.executeQuery();
			while (rs.next()) {
				bean = new UserBean();

				bean.setId(rs.getInt("id"));
				bean.setFirstName(rs.getString("firstName"));
				bean.setLastName(rs.getString("lastName"));
				bean.setLogin(rs.getString("login"));
				bean.setPassword(rs.getString("password"));
				bean.setDob(rs.getDate("dob"));

			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			con.close();
		}
		return bean;
	}

	public UserBean findByLogin(String login) throws Exception {

		Connection con = null;
		UserBean bean = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

			PreparedStatement pmt = con.prepareStatement("select * from st_user where login = ? ");
			pmt.setString(1, login);

			ResultSet rs = pmt.executeQuery();
			while (rs.next()) {
				bean = new UserBean();
				bean.setId(rs.getInt("id"));
				bean.setFirstName(rs.getString("firstName"));
				bean.setLastName(rs.getString("lastName"));
				bean.setLogin(rs.getString("login"));
				bean.setPassword(rs.getString("password"));
				bean.setDob(rs.getDate("dob"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			con.close();

		}
		return bean;
	}

	public UserBean authenticate(String login, String password) throws Exception {
		Connection con = null;
		UserBean bean = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

			PreparedStatement smt = con.prepareStatement("select * from st_user where password = ? and login = ?");
			smt.setString(1, password);
			smt.setString(2, login);

			ResultSet rs = smt.executeQuery();
			while (rs.next()) {
				bean = new UserBean();
				bean.setId(rs.getInt("id"));
				bean.setFirstName(rs.getString("firstname"));
				bean.setLastName(rs.getString("lastname"));
				bean.setLogin(rs.getString("login"));
				bean.setPassword(rs.getString("password"));
				bean.setDob(rs.getDate("dob"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			con.close();
		}
		return bean;
	}

	public List<UserBean> search(UserBean bean, int pageNo, int pageSize) throws Exception {
		Connection con = null;
		List<UserBean> list = new ArrayList<UserBean>();
		StringBuffer sql = new StringBuffer("select * from st_user where 1=1");

		if (bean != null) {
			if (bean.getFirstName() != null && bean.getFirstName().length() > 0) {
				sql.append(" and firstname like '" + bean.getFirstName() + "%'");
			}
			if (bean.getLastName() != null && bean.getLastName().length() > 0) {
				sql.append(" and lastname like '" + bean.getLastName() + "%'");
			}
            if(bean.getLogin() != null && bean.getLogin().length() > 0) {
            	sql.append(" and login like '" +bean.getLogin() + "%'");
            } if(bean.getPassword() != null && bean.getPassword().length() > 0) {
            	sql.append(" and password like '" + bean.getPassword() + "%'");
            }
		}
		if (pageSize > 0) {
			int index = (pageNo - 1) * pageSize;
			sql.append(" limit " + index + ", " + pageSize);
		}
		System.out.println("sql==== " + sql.toString());
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
			PreparedStatement pmt = con.prepareStatement(sql.toString());

			ResultSet rs = pmt.executeQuery();
			while (rs.next()) {
				bean = new UserBean();
				bean.setId(rs.getInt("id"));
				bean.setFirstName(rs.getString("firstname"));
				bean.setLastName(rs.getString("lastname"));
				bean.setLogin(rs.getString("login"));
				bean.setPassword(rs.getString("password"));
				bean.setDob(rs.getDate("dob"));
				list.add(bean);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
		   con.close();
		}
		return list;
	}

}

package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.userDAO;
import com.tap.model.User;
import com.tap.utility.DBconnection;

public class userDAOImpl implements userDAO {
	
	String INSERT_QUERY = "insert into user(userName,email,password,address,role,createdDate,lastLoginDate)"
			+ " Values(?,?,?,?,?,?,?)";
	
	String GET_QUERY = "SELECT * from user WHERE userid=?";
	

	@Override
	public int addUser(User user) {
		
		Connection connection = DBconnection.getConnection();
		 
		try {
			PreparedStatement psmt = connection.prepareStatement(INSERT_QUERY);
			
			psmt.setString(1, user.getUserName());
			psmt.setString(2, user.getEmail());
			psmt.setString(3, user.getPassword());
			psmt.setString(4, user.getAddress());
			psmt.setString(5, user.getRole());
			psmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			psmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			
			
			int i = psmt.executeUpdate();
			System.out.println(i);
			
			return i;
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return 0;
	}


	@Override
	public User getUser(int userId) {
		
		User user = null;
		Connection connection = DBconnection.getConnection();
	
		try {
			PreparedStatement psmt = connection.prepareStatement(GET_QUERY);
			
			psmt.setInt(1, userId);
			
			ResultSet rs = psmt.executeQuery();
			
			while(rs.next())
			{
				int id = rs.getInt("userId");
				String name = rs.getString("username");
				String email = rs.getString("email");
				String password = rs.getString("password");
				String address = rs.getString("address");
				String role = rs.getString("role");
				Timestamp createdDate = rs.getTimestamp("createdDate");
				Timestamp lastLoginDate = rs.getTimestamp("lastLoginDate");
				
				user = new User(id, name, email, password, address, role,
						createdDate, lastLoginDate);
			}
			
			return user;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return null;
	}


	// GET USER BY USERNAME
	@Override
	public User getUserByUsername(String userName) {
		
		User user = null;
		
		String GET_USER_BY_USERNAME =
				"SELECT * FROM user WHERE userName=?";
		
		Connection connection = DBconnection.getConnection();
		
		try {
			PreparedStatement psmt =
					connection.prepareStatement(GET_USER_BY_USERNAME);
			
			psmt.setString(1, userName);
			
			ResultSet rs = psmt.executeQuery();
			
			if(rs.next())
			{
				int id = rs.getInt("userId");
				String name = rs.getString("username");
				String email = rs.getString("email");
				String password = rs.getString("password");
				String address = rs.getString("address");
				String role = rs.getString("role");
				Timestamp createdDate = rs.getTimestamp("createdDate");
				Timestamp lastLoginDate = rs.getTimestamp("lastLoginDate");
				
				user = new User(id, name, email, password, address, role,
						createdDate, lastLoginDate);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return user;
	}


	// GET USER BY EMAIL
	@Override
	public User getUserByEmail(String email) {
		
		User user = null;
		
		String GET_USER_BY_EMAIL =
				"SELECT * FROM user WHERE email=?";
		
		Connection connection = DBconnection.getConnection();
		
		try {
			PreparedStatement psmt =
					connection.prepareStatement(GET_USER_BY_EMAIL);
			
			psmt.setString(1, email);
			
			ResultSet rs = psmt.executeQuery();
			
			if(rs.next())
			{
				int id = rs.getInt("userId");
				String name = rs.getString("username");
				String userEmail = rs.getString("email");
				String password = rs.getString("password");
				String address = rs.getString("address");
				String role = rs.getString("role");
				Timestamp createdDate = rs.getTimestamp("createdDate");
				Timestamp lastLoginDate = rs.getTimestamp("lastLoginDate");
				
				user = new User(id, name, userEmail, password, address, role,
						createdDate, lastLoginDate);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return user;
	}


	@Override
	public void updateUser(User user) {
		
		String UPDATE_QUERY = "UPDATE user SET username=?,email=?,password =?,address=?,lastLoginDate=?"
				+ "Where userid=?";
		
		Connection connection = DBconnection.getConnection();
		
		try {
			PreparedStatement psmt = connection.prepareStatement(UPDATE_QUERY);
			
			psmt.setString(1, user.getUserName());
			psmt.setString(2, user.getEmail());
			psmt.setString(3, user.getPassword());
			psmt.setString(4, user.getAddress());
			psmt.setTimestamp(5, new Timestamp(System.currentTimeMillis()));
			psmt.setInt(6, user.getUserId());			
			
			int i = psmt.executeUpdate();
			System.out.println(i);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}


	@Override
	public void deleteUser(int userId) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public List<User> getAllUser() {
		
		String GET_ALL_USER = "SELECT * from user";
		
		ArrayList<User> list = new ArrayList<User>();
		
		User user = null;
		
		Connection connection = DBconnection.getConnection();
		
		try {
			Statement stmt = connection.createStatement();
			
			ResultSet rs = stmt.executeQuery(GET_ALL_USER);
			
			while(rs.next())
			{
				int id = rs.getInt("userId");
				String name = rs.getString("username");
				String email = rs.getString("email");
				String password = rs.getString("password");
				String address = rs.getString("address");
				String role = rs.getString("role");
				Timestamp createdDate = rs.getTimestamp("createdDate");
				Timestamp lastLoginDate = rs.getTimestamp("lastLoginDate");
				
				user = new User(id, name, email, password, address, role,
						createdDate, lastLoginDate);
				
				list.add(user);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}

}
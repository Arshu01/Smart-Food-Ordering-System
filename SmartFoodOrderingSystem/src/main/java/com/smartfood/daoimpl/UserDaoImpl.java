package com.smartfood.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.smartfood.dao.UserDao;
import com.smartfood.model.User;
import com.smartfood.utility.DbConnection;

public class UserDaoImpl implements UserDao {

    private Connection con;
    String ADD_USER = "INSERT INTO user(username,password,email,address,phoneNumber,role,createdDate,lastLoginDate) VALUES(?,?,?,?,?,?,?,?)";
    String GET_USER = "SELECT * FROM user WHERE userId=?";
    String UPDATE_USER = "UPDATE user SET username=?,password=?,email=?,address=?,phoneNumber=? WHERE userId=?";
    String DELETE_USER = "DELETE FROM user WHERE userId=?";
    String FETCH_ALL_USERS = "SELECT * FROM user";
    public UserDaoImpl() {
        con = DbConnection.getConnection();
    }

    @Override
    public void addUser(User user) {

        

        try (PreparedStatement pstmt = con.prepareStatement(ADD_USER)) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getAddress());
            pstmt.setString(5, user.getPhoneNumber());
            pstmt.setString(6, user.getRole());
            pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User getUser(int userId) {

        User user = null;
    
        try (PreparedStatement pstmt = con.prepareStatement(GET_USER)) {

            pstmt.setInt(1, userId);

            ResultSet result = pstmt.executeQuery();

            if (result.next()) {

            	int userid=result.getInt("userId");
				String username=result.getString("username");
				String password=result.getString("password");
				String email=result.getString("email");
				String address=result.getString("address");
				String phoneNumber=result.getString("phoneNumber");
				String role=result.getString("role");
				Timestamp createdDate=result.getTimestamp("createdDate");
				Timestamp lastLoginDate=result.getTimestamp("lastLoginDate");
				user = new User(userid,username,password,email,address,phoneNumber,role,createdDate,lastLoginDate);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    @Override
    public void updateUser(User user) {

        

        try (PreparedStatement pstmt = con.prepareStatement(UPDATE_USER)) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getAddress());
            pstmt.setString(5, user.getPhoneNumber());
            pstmt.setInt(6, user.getUserId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteUser(int userId) {

        try (PreparedStatement pstmt = con.prepareStatement(DELETE_USER)) {

            pstmt.setInt(1, userId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();
        User user=null;
        try (PreparedStatement pstmt = con.prepareStatement(FETCH_ALL_USERS);
             ResultSet result = pstmt.executeQuery()) {

            while (result.next()) {
            	int userId=result.getInt("userid");
				String username=result.getString("username");
				String password=result.getString("password");
				String email=result.getString("email");
				String address=result.getString("address");
				String phoneNumber=result.getString("phoneNumber");
				String role=result.getString("role");
				Timestamp createdDate=result.getTimestamp("createdDate");
				Timestamp lastLoginDate=result.getTimestamp("lastLoginDate");
				user =new User(userId,username,password,email,address,phoneNumber,role,createdDate,lastLoginDate);
				users.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }
}
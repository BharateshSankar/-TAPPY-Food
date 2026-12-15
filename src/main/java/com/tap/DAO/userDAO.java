package com.tap.DAO;

import java.util.List;

import com.tap.model.User;

public interface userDAO {

    int addUser(User user);

    User getUser(int userId);

    User getUserByUsername(String userName);

    User getUserByEmail(String email);

    void updateUser(User user);

    void deleteUser(int userId);

    List<User> getAllUser();
}

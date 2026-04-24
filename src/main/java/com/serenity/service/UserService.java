package com.serenity.service;

import com.serenity.dao.UserDao;
import com.serenity.entity.User;
import com.serenity.exception.LoginException;
import com.serenity.exception.RegistrationException;
import com.serenity.util.PasswordUtil;
import com.serenity.util.ValidationUtil;

public class UserService {

    private final UserDao userDao;

    public UserService() {
        this.userDao = new UserDao();
    }

    public User login(String username, String password) {
        ValidationUtil.validateRequired(username, "Username");
        ValidationUtil.validateRequired(password, "Password");

        User user = userDao.findByUsername(username);
        
        if (user == null) {
            throw new LoginException("Invalid credentials: User not found.");
        }

        if (!PasswordUtil.checkPassword(password, user.getPassword())) {
            throw new LoginException("Invalid credentials: Incorrect password.");
        }

        return user;
    }

    public void registerUser(String username, String plainPassword, User.Role role) {
        ValidationUtil.validateRequired(username, "Username");
        ValidationUtil.validateRequired(plainPassword, "Password");
        
        if (userDao.findByUsername(username) != null) {
            throw new RegistrationException("Username already exists.");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(PasswordUtil.hashPassword(plainPassword));
        user.setRole(role);

        userDao.save(user);
    }
}

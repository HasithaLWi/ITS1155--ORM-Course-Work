package com.serenity.service;

import com.serenity.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User register(User user);
    User update(User user);
    void delete(Long id);
    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);
    List<User> findAll();
    List<User> findByRole(User.Role role);
    User authenticate(String username, String password);
    void changePassword(Long userId, String oldPassword, String newPassword);
}

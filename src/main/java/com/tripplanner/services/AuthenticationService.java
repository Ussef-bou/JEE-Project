package com.tripplanner.services;

import com.tripplanner.dao.UserDAO;
import com.tripplanner.models.User;
import com.tripplanner.utils.PasswordUtil;

public class AuthenticationService {

    private final UserDAO userDAO = new UserDAO();

    public boolean register(String name, String email, String password) {
        if (userDAO.findByEmail(email) != null) {
            return false; // email déjà utilisé
        }
        String hashed = PasswordUtil.hashPassword(password);
        User newUser = new User(name, email, hashed);
        userDAO.save(newUser);
        return true;
    }

    public User login(String email, String password) {
        User user = userDAO.findByEmail(email);
        if (user != null && PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
            return user;
        }
        return null;
    }
}

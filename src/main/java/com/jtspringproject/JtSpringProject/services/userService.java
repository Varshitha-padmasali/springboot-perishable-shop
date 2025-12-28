package com.jtspringproject.JtSpringProject.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.jtspringproject.JtSpringProject.dao.userDao;
import com.jtspringproject.JtSpringProject.models.User;

@Service
public class userService {

    @Autowired
    private userDao userDao;

    public List<User> getUsers() {
        return userDao.getAllUser();
    }

    public User addUser(User user) {
        try {
            return userDao.saveUser(user);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Add user error");
        }
    }

    public User checkLogin(String username, String password) {
        return userDao.getUser(username, password);
    }

    public boolean checkUserExists(String username) {
        return userDao.userExists(username);
    }

    public User getUserByUsername(String username) {
        return userDao.getUserByUsername(username);
    }
}

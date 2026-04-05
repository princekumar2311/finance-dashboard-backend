package com.finance.dashboard.service;

import com.finance.dashboard.model.User;

import java.util.List;

public interface UserService {
    User save(User user);
    List<User> getAll();
}
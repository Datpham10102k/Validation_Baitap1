package org.example.validation_baitap1.service;

import org.example.validation_baitap1.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static List<User> users = new ArrayList<>();

    @Override
    public void save(User user) {
        users.add(user);
    }
}
package com.demo.first.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private Map<Integer, User> userDb = new HashMap<>();
    public User createUser(User user) {
        userDb.putIfAbsent(user.getId(), user);
        return user;
    }

    public User updateUser(User user) {
        if(!userDb.containsKey(user.getId())){
            return null;
        }
        userDb.put(user.getId(), user);
        return user;
    }

    public boolean deleteUser(int id) {
        if (!userDb.containsKey(id)) {
            return false;
        }

        userDb.remove(id);
        return true;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userDb.values());
    }

    public User getUserbyId(int id) {
        return userDb.get(id);
    }

    public List<User> searchUsers(String name, String email) {
        return  new ArrayList<>(userDb.values());
    }
}

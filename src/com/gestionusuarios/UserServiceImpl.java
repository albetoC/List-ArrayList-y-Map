package com.gestionusuarios;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserServiceImpl implements IUserService {

    private List<User> users = new ArrayList<>();
    private Map<String, User> userMap = new HashMap<>();

    @Override
    public void addUser(User user) {
        users.add(user);
        userMap.put(user.getId(), user);
    }

    @Override
    public User getUserById(String id) {
        return userMap.get(id);
    }

    @Override
    public boolean removeUser(String id) {
        User user = userMap.remove(id);
        if (user != null) {
            return users.remove(user);
        }
        return false;
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}


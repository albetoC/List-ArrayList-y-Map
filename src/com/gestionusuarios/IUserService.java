package com.gestionusuarios;

import java.util.List;

public interface IUserService {
    void addUser(User user);
    User getUserById(String id);
    boolean removeUser(String id);
    List<User> getAllUsers();
}

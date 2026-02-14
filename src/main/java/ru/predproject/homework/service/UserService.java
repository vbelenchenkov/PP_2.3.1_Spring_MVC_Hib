package ru.predproject.homework.service;

import ru.predproject.homework.model.User;
import java.util.List;

public interface UserService {
    void addUser(User user);
    List<User> listUsers();
    User findById(Integer id);
    void deleteUser(Integer id);
    void updateUser(User user);
}

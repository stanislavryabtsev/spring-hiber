package web.service;

import web.model.User;
import java.util.List;

public interface UserService {
     List<User> getAllUsers();
     void addUser(User user);
    User findUserById(Long id);
    void deleteUser(Long id);
    User updateUser(User user);
}

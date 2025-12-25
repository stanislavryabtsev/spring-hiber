package web.dao;


import web.model.User;

import java.util.List;

public interface UserDAO {
    public List<User> findAll();
    public void addUser(User user);
    public User findById(Long id);
    public void deleteUser(Long id);
    public User updateUser(User user);
}

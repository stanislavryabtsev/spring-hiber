package web.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import web.dao.UserDAO;
import web.model.User;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    private final UserDAO userDAO;

    public UserServiceImpl(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    @Transactional(readOnly = true)
    @Override
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    @Transactional
    @Override
    public void addUser(User user) {
        userDAO.addUser(user);
        log.info("user добавлен");
    }

    @Transactional(readOnly = true)
    @Override
    public User findUserById(Long id) {
        User user = userDAO.findById(id);
        if (user == null) {
            log.warn("User с id " + id + " не найден");
            throw new EntityNotFoundException("User с id " + id + " не найден");
        }
        return user;
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        userDAO.deleteUser(id);
        log.info("User удалён");
    }

    @Transactional
    @Override
    public User updateUser(User user) {
        if (userDAO.findById(user.getId()) == null) {
            log.error("Не возможно обновить не существующего user'a");
            throw new EntityNotFoundException("Не возможно обновить не существующего user'a");
        }
        User userMerge = userDAO.updateUser(user);
        log.info("User обнавлен");
        return userMerge;
    }
}

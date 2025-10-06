package ru.netology.nosql.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.netology.nosql.exceptions.FindUserException;
import ru.netology.nosql.model.User;
import ru.netology.nosql.repository.IUserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final IUserRepository repository;

//    @Autowired
    public UserService(IUserRepository repository) {
        this.repository = repository;
    }

    public List<User> getUsers() {
        return repository.findAll();
    }

    public User getUserById(String id) {
        Optional<User> oUser = repository.findById(id);
        if (oUser.isPresent()) {
            return oUser.get();
        }
        else {
            throw new FindUserException("Нет пользователя с id = " + id);
        }
    }

    public List<User> getUsersByName(String name) {
        return repository.findUserByName(name);
    }

    public List<User> getUsersByAge(int age) {
        return repository.findUserByAge(age);
    }

    public User addUser(User user) {
        return repository.save(user);
    }

    public User updateUser(User user) {
        if (repository.existsById(user.getId())) {
            return repository.save(user);
        }
        else {
            throw new FindUserException("Нет пользователя с id = " + user.getId());
        }
    }

    public void deleteUser(String id) {
        repository.deleteById(id);
    }

}

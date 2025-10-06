package ru.netology.nosql.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.netology.nosql.model.User;

import java.util.List;

@Repository
public interface IUserRepository extends MongoRepository<User, String> {

    List<User> findUserByName(String name);

    List<User> findUserByAge(int age);
}

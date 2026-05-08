package com.demo.RestApi.Demo.service;

import com.demo.RestApi.Demo.Exceptions.UserNotFoundException;
import com.demo.RestApi.Demo.controller.UserController;
import com.demo.RestApi.Demo.model.User;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private Map<Integer, User> userDb = new HashMap<>();

    private final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    public User createUser(User user) {
        logger.info("CreatingUser.....INFO");
        logger.debug("CreatingUser.....DEBUG");
        logger.trace("CreatingUser......TRACE");
        logger.warn("CreatingUser.....WARN");
        logger.error("CreatingUser.....ERROR");
        System.out.println(user.getEmail());
        userDb.putIfAbsent(user.getId(), user);
        return user;
    }

    public User updateUser(User user) {
        if (!userDb.containsKey(user.getId()))
//            throw  new IllegalArgumentException("User with ID " + user.getId() + " Does not Exist");
            throw new UserNotFoundException("User With Id " + user.getId() + "Does Not Exist");

        userDb.put(user.getId(), user);
        return user;
    }

    public boolean deleteUser(int id) {
        if (!userDb.containsKey(id))
//            return false;
            throw new UserNotFoundException("User With Id " + id + "Does Not Exist");
        userDb.remove(id);
        return true;
    }

    public List<User> getAllUsers() {
        if (userDb.isEmpty())
            throw new NullPointerException("No User Found In The DataBase");
        return new ArrayList<>(userDb.values());
    }

    public User getUserById(int id) {
        return userDb.get(id);
    }

    public @Nullable List<User> searchUsers(String name, String email) {

       return userDb.values().stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .toList();
    }
}

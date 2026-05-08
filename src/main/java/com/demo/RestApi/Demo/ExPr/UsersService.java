package com.demo.RestApi.Demo.ExPr;



import com.demo.RestApi.Demo.service.UserService;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UsersService {
    private Map<Integer, Users> userDb = new HashMap<>();

//    private final Logger logger = LoggerFactory.getLogger(UserService.class);
    private final Logger logger = LoggerFactory.getLogger(UsersService.class);

    public Users createddUser(Users users) {
        logger.info("CreatedUser....INFO");
        logger.trace("CreatedUser....TRACE");
        logger.debug("CreatedUser....DEBUG");
        logger.warn("CreatedUer....WARN");
        logger.error("CreatedUser....ERROR");
        System.out.println(users.getEmail());
        userDb.putIfAbsent(users.getId(), users);
        return users;
    }

    public Users updateUsers(Users users) {
        if (!userDb.containsKey(users.getId()))
//            throw new IllegalArgumentException("User with id " + users.getId() + " Does not Exits");
            throw new UserNotFound("User with id " + users.getId() + " Does not Exits");
        userDb.put(users.getId(), users);
        return users;
    }

    public boolean deletedUser(int id) {
        if (!userDb.containsKey(id))
            return false;
        userDb.remove(id);
        return true;
    }

    public List<Users> getAllUser(){
        if (userDb.isEmpty())
//            throw new NullPointerException("user not found in the database");
            throw new UserNotFound("user not found in the database");

        return new ArrayList<>(userDb.values());

    }

    public Users getUserById(int id) {
        return userDb.get(id);
    }

    public @Nullable List<Users> searchedUser(String name, String email) {
        return userDb.values().stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .filter(u -> u.getName().equalsIgnoreCase(email))
                .toList();
    }
}

package com.demo.RestApi.Demo;

import com.demo.RestApi.Demo.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/data")
public class Practice {
    private Map<Integer, User> userDb = new HashMap<>();

    @PostMapping
    public String createUser( @RequestBody User user){
        userDb.putIfAbsent(user.getId(), user);
        return "User Created";
    }

    @PutMapping
    public String updateUser(@RequestBody User user){
        if (userDb.containsKey(user.getId()))
            userDb.put(user.getId(), user);

        return "User Updated";
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id){
        userDb.remove(id);
        return "User Deleted";
    }

    @GetMapping
    public List<User> getUsers()  {
        return new ArrayList<>(userDb.values());
    }
}

package com.demo.RestApi.Demo;

import com.demo.RestApi.Demo.model.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/user")
public class Controller {
    private Map<Integer, User> userDb = new HashMap<>();

    @PostMapping
    public String createUser(@RequestBody User user){
        System.out.println(user.getEmail());
        userDb.putIfAbsent(user.getId(), user);
        return "User Created";
    }

    @PutMapping
    public String updatedUser(@RequestBody User user){
        if (userDb.containsKey(user.getId()))
            userDb.put(user.getId(), user);
        return "Updated Successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id){
        userDb.remove(id);
        return "Delete Successfully";
    }

    @GetMapping
    public List<User> getUser(){
        return new ArrayList<>(userDb.values());
    }

}

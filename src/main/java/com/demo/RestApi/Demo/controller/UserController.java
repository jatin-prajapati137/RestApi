package com.demo.RestApi.Demo.controller;

import com.demo.RestApi.Demo.model.User;
import com.demo.RestApi.Demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService = new UserService();
//    private Map<Integer, User> userDb = new HashMap<>();

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User createdUser = userService.createUser(user);

        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

//    @PostMapping
//    public ResponseEntity<User> createUser(@RequestBody User user){
//        System.out.println(user.getEmail());
//        userDb.putIfAbsent(user.getId(), user);
//        // responseEntity se wrap kar diya jis se http status code dhik sake responseEntity wrap karne ka kam karta he
//
//        // both syntax work similarly
////        return ResponseEntity.status(HttpStatus.CREATED).body(user);
//        return new ResponseEntity<>(user, HttpStatus.CREATED);
//    }

    // 1 --> john, john@gmail.com
    // 1 --> alice, john@gamil.com
    @PutMapping
    public ResponseEntity<User> updatedUser(@RequestBody User user){

        User updated = userService.updateUser(user);
        if(updated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(updated);


        // ye code api ka he update karneke liye
//        if (!userDb.containsKey(user.getId()))
////            return ResponseEntity.notFound().build();
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//
//        userDb.put(user.getId(), user);
////        return ResponseEntity.status(HttpStatus.OK).body(user);
//        return ResponseEntity.ok(user);
    }

    // /user/1 user/2 user3/  calling ya fir dynamic url
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        boolean isDeleted = userService.deleteUser(id);
        if (!isDeleted)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.noContent().build();

//        // this is validation
//        if (!userDb.containsKey(id))
//            return "user not found";
//        userDb.remove(id);
//        return "User Deleted";
    }

//    ak method ko 2 url map karne ke liye syntax
//    @GetMapping({"/users", "/user/{id}"})

    // sare user ko retrieve karegi ye endpoint
    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();

        // sare user ke liye he ye
//        return new ArrayList<>(userDb.values());
    }

    // ye bas ak single user ko retrieve karegi
    // /users/100, /users/400
    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable(value = "userId", required = false) int id){
        User  user = userService.getUserById(id);
        if (user == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(user);
        // single user kp retrieve karne ka code
//        if (!userDb.containsKey(id))
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//
//        return ResponseEntity.ok(userDb.get(id));
    }

    // Single url me multiple @PathVariable use kar sakte he
    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<User> getOrder(
            @PathVariable("userId") int id,
            @PathVariable int orderId
    ){
        User  user = userService.getUserById(id);
        if (user == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(user);

        // single url me multiple path add karne bala code
//        System.out.println("ORDER ID" + orderId);
//        if (!userDb.containsKey(id))
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//
//        return ResponseEntity.ok(userDb.get(id));
    }

    // /search?name=john
    // kya multiple Param pass kar sakte he(haa bilkul kar sakte he)
    // @RequestParam me do chiz hoti h medetory and optional agr tume optional karna he to tum @RequestParam(require = false ya true) ka use kar  sakte ho
    @GetMapping("/search")
    public ResponseEntity<List<User>> searchUsers(
            @RequestParam(required = false, defaultValue = "jatin") String name,
            @RequestParam(required = false, defaultValue = "email") String email
    ){
        return ResponseEntity.ok(userService.searchUsers(name,email));

//        System.out.println(name);
//        List<User> users = userDb.values().stream()
//                .filter(u -> u.getName().equalsIgnoreCase(name))
//                .filter(u -> u.getEmail().equalsIgnoreCase(email))
//                .toList();
//        return ResponseEntity.ok(users);
    }


    // @RequestHeader
    // ek hi endpoint me multiple annotation like @PathVarialbe, @RequestParam And @RequestHeader accept kar sakte he
    @GetMapping("/info/{id}")
    public String getInfo(
            @PathVariable int id,
            @RequestParam String name,
            @RequestHeader("User-Agent") String userAgent){
        return "User-Agent: " + userAgent
                + " : " + id
                + " : " + name;
    }

    // Exception Handling Method
    // Custom Exception
    @ExceptionHandler({IllegalArgumentException.class, NullPointerException.class})
    public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
            // single exception ke liye ye use karenge
//            IllegalArgumentException exception
            // multiple exception ke liye ye bala
            Exception exception
    ){
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now());
        errorResponse.put("status", HttpStatus.BAD_REQUEST.value());
        errorResponse.put("error", "Bad Request");
        errorResponse.put("Message", exception.getMessage());
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }


}

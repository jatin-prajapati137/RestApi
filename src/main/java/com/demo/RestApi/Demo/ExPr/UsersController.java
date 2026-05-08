package com.demo.RestApi.Demo.ExPr;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/exception")
public class UsersController {

    UsersService usersService = new UsersService();

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @PostMapping
    public ResponseEntity<Users> createUsers(@RequestBody Users users){
        Users createdUser = usersService.createddUser(users);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Users> updatedUser(@RequestBody Users users){
        Users userUpdated = usersService.updateUsers(users);
        if (userUpdated == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        boolean isDelete = usersService.deletedUser(id);
        if (!isDelete)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<Users> getUsers(){
        return usersService.getAllUser();
    }

    @GetMapping("/{usersId}")
    public ResponseEntity<Users> getUser(@PathVariable(value = "usersId",required = false) int id){
        Users users = usersService.getUserById(id);
        if (users == null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<Users> getOrder(
            @PathVariable int id,
            @PathVariable int orderId
    ){
       Users users =  usersService.getUserById(id);
       if (users == null)
           return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
       return ResponseEntity.ok(users);
    }

    @GetMapping("/searched")
    public ResponseEntity<List<Users>> searchedUser(
            @RequestParam(required = false, defaultValue = "jatin") String name,
            @RequestParam(required = false, defaultValue = "email") String email
    ){
        return ResponseEntity.ok(usersService.searchedUser(name,email));
    }

    @GetMapping("/information/{id}")
    public String getInformation(
            @PathVariable int id,
            @RequestParam String name,
            @RequestHeader("User-Agent") String userAgent
    ){
        return "User-Agent: " + userAgent
                + " " + id
                + " " + name;
    }

//    @ExceptionHandler({IllegalArgumentException.class, NullPointerException.class})
//    public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
//            Exception exception
//    ){
//        Map<String, Object> errorResponses = new HashMap<>();
//        errorResponses.put("timestamp", LocalDateTime.now());
//        errorResponses.put("status", HttpStatus.BAD_REQUEST.value());
//        errorResponses.put("error", "Bab request");
//        errorResponses.put("Message",exception.getMessage());
//        return new ResponseEntity<>(errorResponses, HttpStatus.BAD_REQUEST);
//    }

}

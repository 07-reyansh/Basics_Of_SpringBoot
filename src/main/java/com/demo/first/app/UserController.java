package com.demo.first.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService=new UserService();

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
//        userDb.putIfAbsent(user.getId(), user);
        User createdUser=userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @GetMapping("/{userid}")
    public ResponseEntity<User> getUser(@PathVariable(value="userid",required=false) int id) {
        User user=userService.getUserbyId(id);
        if(user==null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);


    }
    @GetMapping("/{userId}/orders/{ordersId}")
    public ResponseEntity<User> getUserOrder(@PathVariable("userid") int id, @PathVariable("ordersId") int ordersId) {
        User user=userService.getUserbyId(id);
        if(user==null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user) {
        User updated=userService.updateUser(user);
        if(updated==null){
           throw new IllegalArgumentException("User with id "+user.getId()+" not found");
        }
        return ResponseEntity.status(HttpStatus.OK).body(updated);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        boolean isDeleted=userService.deleteUser(id);
        if (!isDeleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.noContent().build();

    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
    @GetMapping("/search")
    //search?name=reyansh
    public ResponseEntity<List<User>> searchUsers(@RequestParam(required = false,defaultValue = "hello") String name
    ,@RequestParam(required = false,defaultValue = "email") String email
    ){
        System.out.println(name);
        return ResponseEntity.status(HttpStatus.OK).body(userService.searchUsers(name,email));
    }
    @GetMapping("/info")
    public String getinfo(@RequestHeader ("User-Agent")  String userAgent) {
        return userAgent;
    }
//  Exception handling method
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,Object>> handleIllegalArgumentException(IllegalArgumentException e) {
        Map<String,Object> map=new HashMap<>();
        map.put("timestamp", LocalDateTime.now());
        map.put("message", e.getMessage());
        map.put("status", HttpStatus.BAD_REQUEST);
        map.put("error", "Bad Request");
        return new ResponseEntity<>(map,HttpStatus.BAD_REQUEST);

    }
}

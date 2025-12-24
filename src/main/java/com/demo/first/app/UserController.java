package com.demo.first.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private Map<Integer, User> userDb = new HashMap<>();

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody User user) {
        userDb.putIfAbsent(user.getId(), user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User created successfully");
    }

    @GetMapping("/{userid}")
    public ResponseEntity<User> getUser(@PathVariable(value="userid",required=false) int id) {
        if (!userDb.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(userDb.get(id));
    }
    @GetMapping("/{userId}/orders/{ordersId}")
    public ResponseEntity<User> getUserOrder(@PathVariable("userid") int id, @PathVariable("ordersId") int ordersId) {
        if (!userDb.containsKey(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        System.out.println(ordersId);

        return ResponseEntity.status(HttpStatus.OK).body(userDb.get(id));
    }

    @PutMapping
    public String updateUser(@RequestBody User user) {
        if (userDb.containsKey(user.getId())) {
            userDb.put(user.getId(), user);
        }
        return "update Successful";

    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        if (!userDb.containsKey(id)) {
            return "user not found";
        }

        userDb.remove(id);
        return "delete Successful";
    }

    @GetMapping
    public List<User> getUsers() {
        return new ArrayList<>(userDb.values());
    }
    @GetMapping("/search")
    //search?name=reyansh
    public ResponseEntity<List<User>> searchUsers(@RequestParam(required = false,defaultValue = "hello") String name
    ,@RequestParam(required = false,defaultValue = "email") String email
    ){
        System.out.println(name);
        return ResponseEntity.status(HttpStatus.OK).body( new ArrayList<>(userDb.values()));
    }
    @GetMapping("/info")
    public String getinfo(@RequestHeader ("User-Agent")  String userAgent) {
        return userAgent;
    }

}

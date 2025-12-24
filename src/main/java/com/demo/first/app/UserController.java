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
private Map<Integer, User>  userDb=new HashMap<>();

@PostMapping
public ResponseEntity<String>  createUser(@RequestBody User user){
    userDb.putIfAbsent(user.getId(),user);
    return ResponseEntity.status(HttpStatus.CREATED).body("User created successfully");
}

@PutMapping
public String updateUser(@RequestBody User user){
    if(userDb.containsKey(user.getId())){
        userDb.put(user.getId(),user);
    }
    return "update Successful";

}
@DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id){
    if(!userDb.containsKey(id)){
        return "user not found";
    }

   userDb.remove(id);
   return "delete Successful";
}
@GetMapping
    public List<User> getUsers(){
    return new ArrayList<>(userDb.values());
}

}

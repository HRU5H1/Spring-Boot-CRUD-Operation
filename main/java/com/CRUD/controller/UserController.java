package com.CRUD.controller;

import com.CRUD.model.CreateUserRequest;
import com.CRUD.model.UpdateUserRequest;
import com.CRUD.model.User;
import com.CRUD.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody CreateUserRequest createUserRequest){
        userService.createUser(createUserRequest);
        return ResponseEntity.ok().body("User Created Successfully !!");
    }

    @GetMapping
    public ResponseEntity<List<User>>getAllUsers(){
        return ResponseEntity.ok().body(userService.getAllUsers());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable String id, @RequestBody UpdateUserRequest updateUserRequest){
        userService.updateUser(id, updateUserRequest);
        return ResponseEntity.ok().body("User updated successfully !!");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable String id){
        userService.deleteUser(id);
        return ResponseEntity.ok().body("User deleted successfully !!");
    }
}


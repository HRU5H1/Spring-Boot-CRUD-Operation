package com.CRUD.service;

import com.CRUD.dto.UserRepository;
import com.CRUD.model.CreateUserRequest;
import com.CRUD.model.UpdateUserRequest;
import com.CRUD.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    //CRUD Operations
    //C- Create
    //R- Read
    //U- Update
    //D- Delete

    // Create-Creating a new user
    public void createUser(CreateUserRequest createUserRequest){
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setName(createUserRequest.getName());
        user.setEmail(createUserRequest.getEmail());
        userRepository.save(user);
    }

    //Read - Reading the data from DB
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    //Update - Updating the user
    public void updateUser(String id, UpdateUserRequest updateUserRequest){
        Optional<User> optionalUser = userRepository.findById(id);
        if(optionalUser.isEmpty()){
            throw new RuntimeException("User not found with given Id: ".concat(id));
        }
        User user = optionalUser.get();
        if(!ObjectUtils.isEmpty(updateUserRequest.getName())){
            user.setName(updateUserRequest.getName());
        }

        if(!ObjectUtils.isEmpty(updateUserRequest.getEmail())){
            user.setEmail(updateUserRequest.getEmail());
        }
        userRepository.save(user);
    }

    public void deleteUser(String id){
        Optional<User> optionalUser = userRepository.findById(id);
        if(optionalUser.isEmpty()){
            throw new RuntimeException("User not found with given Id: ".concat(id));
        }
        userRepository.deleteById(id);
    }


}


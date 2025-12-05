package com.fresco.tenderManagement.service;


import com.fresco.tenderManagement.model.UserModel;
import com.fresco.tenderManagement.repository.RoleRepository;
import com.fresco.tenderManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Component
public class UserService {

      /*
   Implement the business logic for the UserService  operations in this class
   Make sure to add required annotations
    */

@Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;


    //get user by email
   /* public UserModel getUserByEmail(String email)
    {
        Optional<UserModel> usermodel = userRepository.findByEmail(email);
        return usermodel;
    }*/
}

package com.fresco.tenderManagement.service;



import com.fresco.tenderManagement.model.UserModel;
import com.fresco.tenderManagement.repository.RoleRepository;
import com.fresco.tenderManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.*;

@Component
public class LoginService implements UserDetailsService {

      /*
   Implement the business logic for the LoginService  operations in this class
   Make sure to add required annotations
    */


    @Autowired
    private UserService userService;


    @Autowired
    UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));

        List<GrantedAuthority> roles =
                List.of(new SimpleGrantedAuthority(user.getRole().getRolename()));

        // IMPORTANT: SUBJECT = EMAIL
        return new User(user.getEmail(), user.getPassword(), roles);

    }
}


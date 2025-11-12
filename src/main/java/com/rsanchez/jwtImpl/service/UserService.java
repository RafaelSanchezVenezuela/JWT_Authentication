package com.rsanchez.jwtImpl.service;

import com.rsanchez.jwtImpl.model.Role;
import com.rsanchez.jwtImpl.model.User;

import java.util.Optional;

public interface UserService {
    User saveUser(User user);

    Optional<User> findByUsername(String username);

    //void changeRole(Role role, String username);
}

package com.rsanchez.jwtImpl.service;

import com.rsanchez.jwtImpl.model.Role;
import com.rsanchez.jwtImpl.model.User;
import com.rsanchez.jwtImpl.security.jwt.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    @Value("${service.security.secure-key-username}")
    private String APP_USER_TEST;

    @Value("${service.security.secure-key-password}")
    private String APP_PASS_TEST;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtProvider jwtProvider;

    @Override
    public User saveUser(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER);
        user.setFechaCreacion(LocalDateTime.now());

        String jwt = jwtProvider.generateToken(user);
        user.setToken(jwt);

        return user;
    }

    @Override
    public Optional<User> findByUsername(String username){
        User user = new User();
        user.setUsername(APP_USER_TEST);
        user.setPassword(passwordEncoder.encode(APP_PASS_TEST));
        user.setRole(Role.USER);
        user.setFechaCreacion(LocalDateTime.now());

        String jwt = jwtProvider.generateToken(user);
        return Optional.of(user);

    }
    //@Transactional   //YA que esta metodo del Repositorio esta ejecutando una Query
    //@Override
    //public void changeRole(Role role, String username){
    //    userRepository.updateUserRole(username, role);
    //}
}

package com.rsanchez.jwtImpl.service;

import com.rsanchez.jwtImpl.model.User;
import com.rsanchez.jwtImpl.security.UserPrincipal;
import com.rsanchez.jwtImpl.security.jwt.JwtProvider;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationServiceImpl implements AuthenticationService{
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtProvider jwtProvider;

    @Override
    public User signInAndReturnToken(User signInRequest){
        System.out.println("From AuthenticationManager==>" + signInRequest.getUsername() );
        System.out.println("From AuthenticationManager==>" + signInRequest.getPassword() );
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(signInRequest.getUsername(),signInRequest.getPassword())
        );
        System.out.println("From AuthenticationManager Paso 2");
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        System.out.println("From AuthenticationManager Paso 3");
        String jwt = jwtProvider.generateToken(userPrincipal);
        System.out.println("From AuthenticationManager Paso 4");
        User sigInUser = userPrincipal.getUser();
        System.out.println("JWT==>" +jwt);
        sigInUser.setToken(jwt);

        return sigInUser;
    }
}

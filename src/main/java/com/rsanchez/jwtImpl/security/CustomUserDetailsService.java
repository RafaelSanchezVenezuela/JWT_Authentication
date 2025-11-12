package com.rsanchez.jwtImpl.security;

import com.rsanchez.jwtImpl.model.User;
import com.rsanchez.jwtImpl.service.UserService;
import com.rsanchez.jwtImpl.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("From loadUserByUsername==>" + username );
        User user = userService.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("User Not Found:"+ username ));
        System.out.println("From loadUserByUsername==>" + user.getUsername() );
        Set<GrantedAuthority> authorities = Set.of(SecurityUtils.convertToAuthority(user.getRole().name()));
        return UserPrincipal.builder()
                .user(user)
                .id(user.getId())
                .username(username)
                .password(user.getPassword())
                .authorities(authorities)
                .build();
    }
}


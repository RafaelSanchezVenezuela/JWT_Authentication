package com.rsanchez.jwtImpl.security.jwt;

import com.rsanchez.jwtImpl.model.User;
import com.rsanchez.jwtImpl.security.UserPrincipal;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;

public interface JwtProvider {

    String generateToken(UserPrincipal auth);

    String generateToken(User user);

    Authentication getAuthentication(HttpServletRequest request);

    boolean isTokenValid(HttpServletRequest request);
}

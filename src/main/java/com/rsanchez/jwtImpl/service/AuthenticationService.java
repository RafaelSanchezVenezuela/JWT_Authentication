package com.rsanchez.jwtImpl.service;

import com.rsanchez.jwtImpl.model.User;

public interface AuthenticationService {
    User signInAndReturnToken(User signInRequest);
}

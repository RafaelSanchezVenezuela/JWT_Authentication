package com.rsanchez.jwtImpl.model;

import lombok.Data;
import org.springframework.data.annotation.Transient;

import java.time.LocalDateTime;

@Data
public class User {

    private Long id;

    private String username;

    private String password;

    private String nombre;

    private LocalDateTime fechaCreacion;

    private Role role;

    @Transient
    private String token;
}

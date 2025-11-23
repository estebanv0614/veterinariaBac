package com.veterinaria.authentication.domain.model;

import com.veterinaria.authentication.domain.model.exceptions.BusinessExceptions;
import com.veterinaria.authentication.domain.model.exceptions.BusinessMessageExceptions;
import lombok.Getter;
import lombok.ToString;

import java.time.OffsetDateTime;

@Getter
@ToString
public class User {

    private final String username;
    private final String password;
    private final Role role;
    private final Boolean status;


    public User(String username, String password, Role role, Boolean status) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.status = status;
    }

}

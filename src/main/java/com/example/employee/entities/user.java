package com.example.employee.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class user {

    private String name;
    private String email;
    private String password;
    private String dob;

    public user(String name, String email, String password, String dob) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.dob = dob;
    }

    public user() {
    }
}

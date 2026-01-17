package com.ss.media.service;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final String ADMIN_EMAIL = "ricky1103raj@gmail.com";
    private final String ADMIN_PASSWORD = "ricky@1103";

    public boolean authenticate(String email, String password) {
        return ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password);
    }
}


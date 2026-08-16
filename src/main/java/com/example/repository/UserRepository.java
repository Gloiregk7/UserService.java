package com.example.repository;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    public String findUserById(Long id) {
        return "User #" + id;
    }
}
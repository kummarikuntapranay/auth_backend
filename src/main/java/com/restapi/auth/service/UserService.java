package com.restapi.auth.service;

import com.restapi.auth.entity.User;

public interface UserService {

    User findByEmail(String email);

    User saveUser(User user);

    boolean existsByEmail(String email);
}

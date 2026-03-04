package com.jhx.big_event.service;

import com.jhx.big_event.pojo.User;

import java.security.NoSuchAlgorithmException;

public interface UserService {
    User findByUserName(String username);
    void register(String username, String password) throws NoSuchAlgorithmException;
    void update(User user);
    void updateAvatar(String avatarUrl);
    void updatePwd(String newPwd);
}

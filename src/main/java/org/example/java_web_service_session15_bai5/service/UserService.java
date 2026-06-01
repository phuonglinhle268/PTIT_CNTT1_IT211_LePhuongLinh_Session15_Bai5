package org.example.java_web_service_session15_bai5.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final Map<String, String> users = new ConcurrentHashMap<>();

    public boolean existsByUsername(String username) {
        return users.containsKey(username);
    }

    public void save(String username, String encodedPassword) {
        users.put(username, encodedPassword);
    }

    public String findPasswordByUsername(String username) {
        return users.get(username);
    }
}
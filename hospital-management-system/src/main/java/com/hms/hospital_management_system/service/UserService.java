package com.hms.hospital_management_system.service;

import com.hms.hospital_management_system.entity.User;
import com.hms.hospital_management_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // LOGIN LOGIC
    public boolean login(String username, String password) {

        User user = userRepository.findByUsername(username).orElse(null);

        if (user != null && user.getPassword().equals(password)) {
            return true;
        }

        return false;
    }

    // REGISTER USER
    public void register(User user) {
        userRepository.save(user);
    }
}
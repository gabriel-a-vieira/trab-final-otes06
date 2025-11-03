package com.otes06.trabfinal.loginsystem.services;

import com.otes06.trabfinal.loginsystem.models.User;
import com.otes06.trabfinal.loginsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public int registerNewUserServiceMethod(String fName, String lName, String email, String password) {
        return userRepository.registerNewUser(fName, lName, email, password);
    }

    public List<String> checkUserEmail(String email) {
        return userRepository.checkUserEmail(email);
    }

    public String checkUserPasswordByEmail(String email) {
        return userRepository.checkUserPasswordByEmail(email);
    }

    public User getUserDetailsByEmail(String email) {
        return userRepository.getUserDetailByEmail(email);
    }

}

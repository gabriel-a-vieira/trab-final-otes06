package com.otes06.trabfinal.loginsystem.rest_controllers;

import com.otes06.trabfinal.loginsystem.models.Login;
import com.otes06.trabfinal.loginsystem.models.User;
import com.otes06.trabfinal.loginsystem.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class LoginApiController {

    @Autowired
    UserService userService;

    @PostMapping("/user/login")
    public ResponseEntity authenticateUser(@RequestBody Login login) {

        List<String> userEmail = userService.checkUserEmail(login.getEmail());

        if (userEmail.isEmpty() || userEmail == null) {
            return new ResponseEntity("E-mail não encontrado", HttpStatus.NOT_FOUND);
        }

        String hashed_password = userService.checkUserPasswordByEmail(login.getEmail());

        if (!BCrypt.checkpw(login.getPassword(), hashed_password)) {
            return new ResponseEntity("Usuário ou senha inválidos", HttpStatus.NOT_FOUND);
        }

        User user = userService.getUserDetailsByEmail(login.getEmail());

        return new ResponseEntity(user, HttpStatus.OK);

    }

}

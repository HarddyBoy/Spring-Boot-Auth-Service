package com.SpringBootJWTAuth.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBootJWTAuth.Entity.User;
import com.SpringBootJWTAuth.Services.AuthService;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user){
        return authService.register(user);
    }


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user){
        return authService.login(user);
    }
    

}

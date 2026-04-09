package com.example.jwt.controller;
import com.example.jwt.model.User;
import com.example.jwt.repository.UserRepository;
import com.example.jwt.security.JwtUtil;
import org.springframework.web.bind.annotation.*;
@RestController
@CrossOrigin("*")
public class AuthController {
    private final UserRepository repo;
    private final JwtUtil jwt = new JwtUtil();
    public AuthController(UserRepository repo){this.repo=repo;}
    @PostMapping("/login")
    public String login(@RequestBody User user){
        User db=repo.findByUsername(user.getUsername());
        if(db!=null && db.getPassword().equals(user.getPassword())){
            return jwt.generateToken(user.getUsername());
        }
        return "Invalid";
    }
    @PostMapping("/register")
    public User register(@RequestBody User user){
        return repo.save(user);
    }
}
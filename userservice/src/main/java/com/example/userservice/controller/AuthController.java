package com.example.userservice.controller;

import com.example.userservice.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {private final JwtService jwtService;

    @PostMapping("/token")
    public Map<String,String> generateToken(@RequestParam String username){

        String token = jwtService.generateToken(username);

        return Map.of("token",token);
    }

    @GetMapping("/tokens")
    public Map<String,String> generateToken(){
        System.out.println("TOKEN API CALLED");
        String token = "hh";

        return Map.of("token",token);
    }

}

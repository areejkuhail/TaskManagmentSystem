/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.registration;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/register")
public class RegistrationController {

    @GetMapping("/{userId}")
    public String register(@PathVariable String userId) {

        RestTemplate restTemplate = new RestTemplate();

        String user = restTemplate.getForObject(
            "http://localhost:8081/users/" + userId,
            String.class
        );

        return "Registration done for: " + user;
    }
}

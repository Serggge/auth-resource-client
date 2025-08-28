package ru.serggge.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.serggge.entity.User;
import ru.serggge.repositories.UserRepository;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class HelloController {

    private final UserRepository userRepository;

    @GetMapping("/hello")
    public Authentication greeting(Authentication authentication) {
        return authentication;
    }

    @GetMapping("/home")
    public String homePage() {
        return "homepage.html";
    }

    @GetMapping("/test")
    public Optional<User> getUser() {
        return userRepository.findByUsername("user");
    }
}
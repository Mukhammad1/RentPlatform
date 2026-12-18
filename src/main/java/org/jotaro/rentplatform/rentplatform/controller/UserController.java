package org.jotaro.rentplatform.rentplatform.controller;

import org.jotaro.rentplatform.rentplatform.entity.User;
import org.jotaro.rentplatform.rentplatform.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUser() {
        return userService.getAllUser();
    }


    @GetMapping("/me")
    public Optional<User> getUser(@AuthenticationPrincipal UserDetails userDetails) {
        return userService.getUserByEmail(userDetails.getUsername());
    }

    @PostMapping
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @DeleteMapping("/me")
    public String deleteUser(@AuthenticationPrincipal UserDetails userDetails) {
        return userService.deleteUser(userDetails.getUsername());

    }

    @PatchMapping("/me")
    public String changeUser(@AuthenticationPrincipal UserDetails userDetails, @RequestBody User updatedUser) {
        return userService.changeUser(userDetails.getUsername(), updatedUser);
    }


}

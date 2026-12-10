package org.jotaro.rentplatform.rentplatform.controller;

import org.jotaro.rentplatform.rentplatform.entity.User;
import org.jotaro.rentplatform.rentplatform.service.UserService;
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

    @GetMapping("/{id}")
    public Optional<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);

    }

    @PutMapping("/{id}")
    public String changeUser(@PathVariable Long id, @RequestBody User updatedUser) {
        return userService.changeUser(id, updatedUser);
    }


}

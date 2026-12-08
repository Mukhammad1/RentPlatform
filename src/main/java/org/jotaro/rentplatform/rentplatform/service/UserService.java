package org.jotaro.rentplatform.rentplatform.service;

import org.jotaro.rentplatform.rentplatform.entity.User;
import org.jotaro.rentplatform.rentplatform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUser() {
       return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
       return userRepository.findById(id);
    }

    public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "Пользователь с id: " + id + " удален";
    }

    public String changeUser(Long id, User updatedUser) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return "Пользователь не найден";
        }
        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        userRepository.save(user);
        return "Пользователь с id: " + id + " - успешно изменен";

    }
}

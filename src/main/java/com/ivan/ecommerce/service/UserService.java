package com.ivan.ecommerce.service;

import com.ivan.ecommerce.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.ivan.ecommerce.dto.UserRequestDTO;
import com.ivan.ecommerce.entity.User;
import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(UserRequestDTO dto) {

        User user = new User(
                dto.name(),
                dto.email(),
                dto.password(),
                "CUSTOMER",
                LocalDateTime.now()
        );

        return userRepository.save(user);
    }
}

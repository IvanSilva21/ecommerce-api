package com.ivan.ecommerce.controller;

import com.ivan.ecommerce.dto.UserRequestDTO;
import com.ivan.ecommerce.entity.User;
import com.ivan.ecommerce.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody UserRequestDTO dto) {
        return userService.createUser(dto);
    }
}

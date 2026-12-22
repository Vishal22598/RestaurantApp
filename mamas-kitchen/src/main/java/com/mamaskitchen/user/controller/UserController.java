package com.mamaskitchen.user.controller;

import com.mamaskitchen.common.response.ApiResponse;
import com.mamaskitchen.user.dto.CustomerRegistrationRequest;
import com.mamaskitchen.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ApiResponse<Long> registerCustomer(
            @Valid @RequestBody CustomerRegistrationRequest request) {

        Long userId = userService.registerCustomer(request);

        return new ApiResponse<>(
                true,
                "Customer registered successfully!",
                userId
        );
    }
}

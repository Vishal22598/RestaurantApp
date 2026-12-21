package com.mamaskitchen.user;

import com.mamaskitchen.common.response.ApiResponse;
import com.mamaskitchen.user.dto.CustomerRegistrationRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @PostMapping("/register")
    public ApiResponse<String> registerCustomer(
            @Valid @RequestBody CustomerRegistrationRequest request) {

        return new ApiResponse<>(
                true,
                "Customer registration data validated successfully!",
                request.getEmail()
        );
    }
}

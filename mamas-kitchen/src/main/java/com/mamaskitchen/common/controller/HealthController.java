
package com.mamaskitchen.common.controller;

import com.mamaskitchen.common.exception.ResourceNotFoundException;
import com.mamaskitchen.common.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    @GetMapping
    public ApiResponse<Void> checkHealth() {
        return new ApiResponse<>(
                true,
                "Mama's Kitchen Backend is running successfully!",
                null
        );
    }


    @GetMapping("/test-error")
    public ApiResponse<Void> testError() {
        throw new ResourceNotFoundException("Test resource not found!");
    }

}

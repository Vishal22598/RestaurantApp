package com.mamaskitchen.user.service;

import com.mamaskitchen.common.exception.EmailAlreadyExistsException;
import com.mamaskitchen.user.dto.CustomerRegistrationRequest;
import com.mamaskitchen.user.entity.User;
import com.mamaskitchen.user.entity.UserRole;
import com.mamaskitchen.user.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Long registerCustomer(CustomerRegistrationRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email is already registered!"
            );
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );
        user.setRole(UserRole.CUSTOMER);
        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        return savedUser.getId();
    }
}

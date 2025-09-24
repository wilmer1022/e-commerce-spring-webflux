package com.wdgg.auth_ms.infrastructure.adapter.in.api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.wdgg.auth_ms.application.port.in.UserUseCase;
import com.wdgg.auth_ms.infrastructure.adapter.in.dto.UserAdminRequest;
import com.wdgg.auth_ms.infrastructure.adapter.in.dto.UserRequest;
import com.wdgg.auth_ms.infrastructure.adapter.in.dto.UserResponse;
import com.wdgg.auth_ms.infrastructure.adapter.in.mappers.UserMapper;

import reactor.core.publisher.Mono;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserUseCase userUseCase;
    private final UserMapper userMapper;

    public UserController(UserUseCase userUseCase, UserMapper userMapper) {
        this.userUseCase = userUseCase;
        this.userMapper = userMapper;
    }

    // Public Routes
    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UserResponse> createNewUser(@RequestBody UserRequest userRequest) {
        return userUseCase.createUser(userMapper.requestToDomain(userRequest))
                .map(userMapper::domainToResponse);
    }

    @GetMapping("/search/{email}")
    public Mono<UserResponse> getUserByEmail(@PathVariable String email) {
        return userUseCase.getUserByEmail(email)
                .map(userMapper::domainToResponse);
    }

    // Admin Routes
    @PostMapping("/admin/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UserResponse> createNewUserWithRole(@RequestBody UserAdminRequest userRequest) {
        return userUseCase.createUser(userMapper.requestAdmintoDomain(userRequest), userRequest.role())
                .map(userMapper::domainToResponse);
    }
}

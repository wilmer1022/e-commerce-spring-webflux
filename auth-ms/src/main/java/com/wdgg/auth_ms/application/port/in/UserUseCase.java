package com.wdgg.auth_ms.application.port.in;

import com.wdgg.auth_ms.domain.model.User;

import reactor.core.publisher.Mono;

public interface UserUseCase {
    
    Mono<User> createUser(User user);

    Mono<User> createUser(User user, String role);

    Mono<User> getUserByEmail(String email);
}

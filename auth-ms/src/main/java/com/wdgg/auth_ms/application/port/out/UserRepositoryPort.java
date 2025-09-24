package com.wdgg.auth_ms.application.port.out;

import com.wdgg.auth_ms.domain.model.User;

import reactor.core.publisher.Mono;

public interface UserRepositoryPort {

    Mono<User> save(User user);

    Mono<User> findByEmail(String id);
}

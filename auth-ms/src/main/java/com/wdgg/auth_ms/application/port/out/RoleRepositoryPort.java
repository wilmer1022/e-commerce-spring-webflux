package com.wdgg.auth_ms.application.port.out;

import java.util.UUID;

import com.wdgg.auth_ms.domain.model.Role;

import reactor.core.publisher.Mono;

public interface RoleRepositoryPort {

    Mono<Role> getRoleByName(String name);

    Mono<Role> getRoleById(UUID id);
}

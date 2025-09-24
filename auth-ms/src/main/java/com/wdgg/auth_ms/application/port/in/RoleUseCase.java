package com.wdgg.auth_ms.application.port.in;


import com.wdgg.auth_ms.domain.model.Role;

import reactor.core.publisher.Mono;

public interface RoleUseCase {
    
    Mono<Role> getRoleByName(String name);
}

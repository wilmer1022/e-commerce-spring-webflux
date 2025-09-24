package com.wdgg.auth_ms.application.service;

import org.springframework.stereotype.Service;

import com.wdgg.auth_ms.application.port.in.RoleUseCase;
import com.wdgg.auth_ms.application.port.out.RoleRepositoryPort;
import com.wdgg.auth_ms.domain.exceptions.RoleNotFoundException;
import com.wdgg.auth_ms.domain.model.Role;

import reactor.core.publisher.Mono;

@Service
public class RoleService implements RoleUseCase {

    private final RoleRepositoryPort roleRepository;

    public RoleService(RoleRepositoryPort roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public Mono<Role> getRoleByName(String name) {
        return roleRepository.getRoleByName(name)
                .switchIfEmpty(Mono.error(new RoleNotFoundException("Role with name " + name + " not found!")));
    }
}

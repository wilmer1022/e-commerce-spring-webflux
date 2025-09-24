package com.wdgg.auth_ms.infrastructure.adapter.out.persistence;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.wdgg.auth_ms.application.port.out.RoleRepositoryPort;
import com.wdgg.auth_ms.domain.model.Role;
import com.wdgg.auth_ms.infrastructure.adapter.in.mappers.RoleMapper;

import reactor.core.publisher.Mono;

@Component
public class ReactiveRoleRepository implements RoleRepositoryPort {

    private final SpringDataRoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public ReactiveRoleRepository(SpringDataRoleRepository roleRepository, RoleMapper roleMapper) {
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
    }

    @Override
    public Mono<Role> getRoleByName(String name) {
        return roleRepository.findByRole(name).map(roleMapper::entityToDomain);
    }

    @Override
    public Mono<Role> getRoleById(UUID id) {
        return roleRepository.findById(id).map(roleMapper::entityToDomain);
    }
}

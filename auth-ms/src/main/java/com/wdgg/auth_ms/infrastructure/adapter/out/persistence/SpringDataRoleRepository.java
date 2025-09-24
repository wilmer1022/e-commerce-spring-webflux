package com.wdgg.auth_ms.infrastructure.adapter.out.persistence;

import java.util.UUID;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.wdgg.auth_ms.infrastructure.adapter.out.entity.RoleEntity;

import reactor.core.publisher.Mono;

@Repository
public interface SpringDataRoleRepository extends ReactiveCrudRepository<RoleEntity, UUID> {
    
    Mono<RoleEntity> findByRole(String role);
}

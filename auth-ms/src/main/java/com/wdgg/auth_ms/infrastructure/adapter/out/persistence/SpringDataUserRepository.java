package com.wdgg.auth_ms.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Repository;

import com.wdgg.auth_ms.infrastructure.adapter.out.entity.UserEntity;

import reactor.core.publisher.Mono;

import java.util.UUID;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

@Repository
public interface SpringDataUserRepository extends ReactiveCrudRepository<UserEntity, UUID> {
    
    Mono<UserEntity> findByEmail(String email);
}

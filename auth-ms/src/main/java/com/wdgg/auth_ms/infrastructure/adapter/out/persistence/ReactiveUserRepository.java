package com.wdgg.auth_ms.infrastructure.adapter.out.persistence;

import org.springframework.stereotype.Component;

import com.wdgg.auth_ms.application.port.out.RoleRepositoryPort;
import com.wdgg.auth_ms.application.port.out.UserRepositoryPort;
import com.wdgg.auth_ms.domain.model.User;
import com.wdgg.auth_ms.infrastructure.adapter.in.mappers.UserMapper;
import com.wdgg.auth_ms.infrastructure.adapter.out.entity.UserEntity;

import reactor.core.publisher.Mono;

@Component
public class ReactiveUserRepository implements UserRepositoryPort {

    private final SpringDataUserRepository userRepository;
    private final RoleRepositoryPort roleRepository;
    private final UserMapper userMapper;

    public ReactiveUserRepository(SpringDataUserRepository userRepository, RoleRepositoryPort roleRepository,
            UserMapper userMapper) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userMapper = userMapper;
    }

    @Override
    public Mono<User> save(User user) {
        return userRepository.save(userMapper.domainToEntity(user))
                .map(userMapper::entityToDomain);
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return userRepository.findByEmail(email)
                .flatMap(this::loadUserRoleAndToDomain);
    }

    private Mono<User> loadUserRoleAndToDomain(UserEntity userEntity) {
        return roleRepository.getRoleById(userEntity.getRoleId())
                .map(domainRole -> new User(
                        userEntity.getId(),
                        userEntity.getDocumentNumber(),
                        userEntity.getFirstName(),
                        userEntity.getLastName(),
                        userEntity.getBirthDate(),
                        userEntity.getAddress(),
                        userEntity.getPhoneNumber(),
                        userEntity.getEmail(),
                        userEntity.getPassword(),
                        domainRole,
                        userEntity.getCreatedAt(),
                        userEntity.getUpdatedAt()));
    }
}

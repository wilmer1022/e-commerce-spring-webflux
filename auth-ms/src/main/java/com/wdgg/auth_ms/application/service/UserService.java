package com.wdgg.auth_ms.application.service;

import java.util.Objects;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wdgg.auth_ms.application.port.in.UserUseCase;
import com.wdgg.auth_ms.application.port.out.UserRepositoryPort;
import com.wdgg.auth_ms.domain.exceptions.UserNotFoundException;
import com.wdgg.auth_ms.domain.exceptions.UserValidationException;
import com.wdgg.auth_ms.domain.model.User;
import com.wdgg.auth_ms.domain.validations.UserValidator;

import reactor.core.publisher.Mono;

@Service
public class UserService implements UserUseCase {

    private final UserRepositoryPort userRepository;
    private final RoleService roleService;

    public UserService(UserRepositoryPort userRepository, RoleService roleService) {
        this.userRepository = userRepository;
        this.roleService = roleService;
    }

    @Override
    public Mono<User> createUser(User user) {
        return this.createUser(user, "CLIENT");
    }

    public Mono<User> createUser(User user, String role) {
        return validateAndCreateUser(user, role);
    }

    @Override
    public Mono<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .switchIfEmpty(Mono.error(new UserNotFoundException("User with email " + email + " not found!")));
    }

    // Auxiliary functions
    private Mono<User> validateAndCreateUser(User user, String roleName) {
        return Mono.just(user)
                .flatMap(u -> {
                    UserValidator validator = new UserValidator(u);
                    var errors = Stream.of(
                                    validator.validateDocumentNumber(),
                                    validator.validateFirstName(),
                                    validator.validateLastName(),
                                    validator.validateEmail(),
                                    validator.validatePassword(),
                                    validator.validateEmailFormat())
                            .filter(Objects::nonNull)
                            .toList();

                    if (!errors.isEmpty()) {
                        return Mono.error(new UserValidationException(errors));
                    }
                    
                    return userRepository.findByEmail(u.email())
                            .flatMap(userRetrieved -> Mono.error(new IllegalArgumentException(
                                    "The email " + u.email() + " is already registered!")))
                            .switchIfEmpty(
                                    Mono.defer(() -> roleService.getRoleByName(roleName)
                                            .flatMap(roleRetrieved -> {
                                                final User userWithRole = new User(
                                                        null,
                                                        u.documentNumber(),
                                                        u.firstName(),
                                                        u.lastName(),
                                                        u.birthDate(),
                                                        u.address(),
                                                        u.phoneNumber(),
                                                        u.email(),
                                                        u.password(),
                                                        roleRetrieved,
                                                        null,
                                                        null);
                                                return userRepository.save(userWithRole);
                                            })))
                            .cast(User.class);
                });
    }
}

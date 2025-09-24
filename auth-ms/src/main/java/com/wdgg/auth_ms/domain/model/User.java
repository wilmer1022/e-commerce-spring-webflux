package com.wdgg.auth_ms.domain.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record User(
        UUID id,
        String documentNumber,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String address,
        String phoneNumber,
        String email,
        String password,
        Role role,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}

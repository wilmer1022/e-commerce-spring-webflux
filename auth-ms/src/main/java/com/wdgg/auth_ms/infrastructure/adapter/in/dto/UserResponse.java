package com.wdgg.auth_ms.infrastructure.adapter.in.dto;

import java.time.LocalDate;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String documentNumber,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String address,
        LocalDate birthDate) {

}

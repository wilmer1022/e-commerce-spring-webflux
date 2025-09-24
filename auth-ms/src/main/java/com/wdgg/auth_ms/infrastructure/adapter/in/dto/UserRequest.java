package com.wdgg.auth_ms.infrastructure.adapter.in.dto;

import java.time.LocalDate;

public record UserRequest(
        String documentNumber,
        String firstName,
        String lastName,
        LocalDate birthDate,
        String address,
        String phoneNumber,
        String email,
        String password) {

}

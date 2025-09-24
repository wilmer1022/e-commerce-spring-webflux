package com.wdgg.auth_ms.domain.model;

import java.util.UUID;

public record Role(
        UUID id,
        String role,
        String description) {

}

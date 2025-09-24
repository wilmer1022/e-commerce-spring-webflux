package com.wdgg.auth_ms.infrastructure.adapter.out.entity;

import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("user_roles")
public class RoleEntity {

    @Id
    private UUID id;

    private String role;

    private String description;

    public RoleEntity(UUID id, String role, String description) {
        this.id = id;
        this.role = role;
        this.description = description;
    }

    public UUID getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getDescription() {
        return description;
    }
}

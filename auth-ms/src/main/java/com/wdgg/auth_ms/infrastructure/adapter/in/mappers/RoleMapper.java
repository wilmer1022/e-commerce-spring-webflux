package com.wdgg.auth_ms.infrastructure.adapter.in.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.wdgg.auth_ms.domain.model.Role;
import com.wdgg.auth_ms.infrastructure.adapter.out.entity.RoleEntity;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    RoleMapper INSTANCE = Mappers.getMapper(RoleMapper.class);

    @Mapping(target = "role", source = "role")
    Role entityToDomain(RoleEntity roleEntity);

    @Mapping(target = "role", source = "role")
    RoleEntity domainToEntity(Role role);
}

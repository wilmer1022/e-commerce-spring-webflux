package com.wdgg.auth_ms.infrastructure.adapter.in.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

import com.wdgg.auth_ms.domain.model.User;
import com.wdgg.auth_ms.infrastructure.adapter.in.dto.UserAdminRequest;
import com.wdgg.auth_ms.infrastructure.adapter.in.dto.UserRequest;
import com.wdgg.auth_ms.infrastructure.adapter.in.dto.UserResponse;
import com.wdgg.auth_ms.infrastructure.adapter.out.entity.UserEntity;

@Mapper(
    componentModel = "spring", 
    uses = {RoleMapper.class},
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Mapping(target = "role.id", source = "roleId")
    @Mapping(target = "password", ignore = true)
    User entityToDomain(UserEntity userEntity);

    @Mapping(target = "roleId", source = "role.id")
    UserEntity domainToEntity(User user);

    User requestToDomain(UserRequest userRequest);

    @Mapping(target = "role.role", source = "role")
    User requestAdmintoDomain(UserAdminRequest userAdminRequest);

    UserResponse domainToResponse(User user);
}

package com.repaso.mapstruct;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface UserMapper {

    // Entidad -> DTO: nombres distintos, campos anidados, fecha a String, enum a String
    @Mapping(source = "name", target = "fullName", qualifiedByName = "capitalizar")
    @Mapping(source = "birthDate", target = "birthDate", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "address.city", target = "city")
    @Mapping(source = "address.street", target = "street")
    UserDTO toDto(User user);

    List<UserDTO> toDtoList(List<User> users);

    // DTO -> Entidad: ignorar, valores fijos y expresiones
    @Mapping(source = "fullName", target = "name")
    @Mapping(source = "birthDate", target = "birthDate", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "city", target = "address.city")
    @Mapping(source = "street", target = "address.street")
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    User toEntity(UserDTO dto);

    // PUT: copia el DTO sobre la entidad existente (@MappingTarget)
    @Mapping(source = "fullName", target = "name")
    @Mapping(source = "birthDate", target = "birthDate", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "city", target = "address.city")
    @Mapping(source = "street", target = "address.street")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntity(UserDTO dto, @MappingTarget User user);

    // PATCH: los campos null del DTO no pisan los de la entidad
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "fullName", target = "name")
    @Mapping(source = "birthDate", target = "birthDate", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "city", target = "address.city")
    @Mapping(source = "street", target = "address.street")
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "active", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void patchEntity(UserDTO dto, @MappingTarget User user);

    // Método propio, elegido con qualifiedByName
    @Named("capitalizar")
    default String capitalizar(String value) {
        if (value == null || value.isBlank()) {
            return value;
        }
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }
}

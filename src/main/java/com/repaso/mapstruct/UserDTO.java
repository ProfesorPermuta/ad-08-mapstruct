package com.repaso.mapstruct;

/** Lo que entra y sale por la API: sin password ni createdAt. */
public record UserDTO(
        Long id,
        String fullName,      // en la entidad se llama "name"
        String email,
        String birthDate,     // String "dd/MM/yyyy" <-> LocalDate
        String role,          // String <-> enum Role
        String city,          // address.city
        String street         // address.street
) {}

package com.repaso.mapstruct;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

/** El mapeo se hace en el servicio; el controlador solo conoce DTOs. */
@Service
public class UserService {

    private final Map<Long, User> users = new ConcurrentHashMap<>();   // "base de datos"
    private final AtomicLong sequence = new AtomicLong();
    private final UserMapper mapper;

    public UserService(UserMapper mapper) {
        this.mapper = mapper;

        User ana = new User();
        ana.setName("ana garcía");
        ana.setEmail("ana@mail.com");
        ana.setPassword("secreto-que-no-debe-salir");
        ana.setBirthDate(LocalDate.of(1995, 5, 10));
        ana.setRole(Role.ADMIN);
        ana.setAddress(new Address("Madrid", "Gran Vía 1"));
        ana.setActive(true);
        ana.setCreatedAt(LocalDateTime.now());
        ana.setId(sequence.incrementAndGet());
        users.put(ana.getId(), ana);
    }

    public List<UserDTO> findAll() {
        return mapper.toDtoList(List.copyOf(users.values()));
    }

    public UserDTO findById(Long id) {
        return mapper.toDto(get(id));
    }

    public UserDTO create(UserDTO dto) {
        User user = mapper.toEntity(dto);
        user.setId(sequence.incrementAndGet());
        users.put(user.getId(), user);
        return mapper.toDto(user);
    }

    public UserDTO update(Long id, UserDTO dto) {
        User user = get(id);
        mapper.updateEntity(dto, user);            // modifica la entidad en el sitio
        return mapper.toDto(user);
    }

    public UserDTO patch(Long id, UserDTO dto) {
        User user = get(id);
        mapper.patchEntity(dto, user);             // ignora los nulos
        return mapper.toDto(user);
    }

    /** Devuelve la entidad tal cual, para comprobar que el password sigue ahí. */
    public User getEntity(Long id) {
        return get(id);
    }

    private User get(Long id) {
        User user = users.get(id);
        if (user == null) {
            throw new NoSuchElementException("Usuario no encontrado: " + id);
        }
        return user;
    }
}

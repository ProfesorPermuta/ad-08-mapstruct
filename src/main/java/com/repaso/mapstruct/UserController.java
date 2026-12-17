package com.repaso.mapstruct;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserDTO> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO create(@RequestBody UserDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public UserDTO update(@PathVariable Long id, @RequestBody UserDTO dto) {
        return service.update(id, dto);
    }

    @PatchMapping("/{id}")
    public UserDTO patch(@PathVariable Long id, @RequestBody UserDTO dto) {
        return service.patch(id, dto);
    }

    // Comprueba que la entidad conserva el password aunque la API no lo exponga
    @GetMapping("/{id}/tiene-password")
    public Map<String, Boolean> hasPassword(@PathVariable Long id) {
        return Map.of("tienePassword", service.getEntity(id).getPassword() != null);
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse notFound(NoSuchElementException ex, HttpServletRequest req) {
        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage(), req.getRequestURI(), LocalDateTime.now());
    }
}

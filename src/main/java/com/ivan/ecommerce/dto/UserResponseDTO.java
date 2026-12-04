package com.ivan.ecommerce.dto;

public record UserResponseDTO(
        Long id,
        String name,
        String email,
        String role
) {
}

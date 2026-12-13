package com.ousl.student_management.dto;

public record StudentResponseDTO(
        Long id,
        String name,
        String email,
        String course
) {
}
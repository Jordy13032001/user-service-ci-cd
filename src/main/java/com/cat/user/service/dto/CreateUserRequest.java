package com.cat.user.service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(
		@NotBlank(message = "nombre must be provided") String nombre,
		@NotBlank(message = "apellido must be provided") String apellido,
		@NotBlank(message = "direccion must be provided") String direccion,
		@NotBlank(message = "telefono must be provided") String telefono,
		@NotBlank(message = "correo must be provided") @Email(message = "correo must be a valid email") String correo) {
}

package com.cat.user.service.dto;

import com.cat.user.service.domain.User;
import java.util.UUID;

public record UserResponse(
		UUID id,
		String nombre,
		String apellido,
		String direccion,
		String telefono,
		String correo) {

	public static UserResponse from(User user) {
		return new UserResponse(
				user.getId(),
				user.getNombre(),
				user.getApellido(),
				user.getDireccion(),
				user.getTelefono(),
				user.getCorreo());
	}
}

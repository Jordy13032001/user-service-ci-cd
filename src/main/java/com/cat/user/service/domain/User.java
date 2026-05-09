package com.cat.user.service.domain;

import java.util.Objects;
import java.util.UUID;

public class User {

	private final UUID id;
	private final String nombre;
	private final String apellido;
	private final String direccion;
	private final String telefono;
	private final String correo;

	public User(
			UUID id,
			String nombre,
			String apellido,
			String direccion,
			String telefono,
			String correo) {
		this.id = Objects.requireNonNull(id, "id is required");
		this.nombre = requireText(nombre, "nombre");
		this.apellido = requireText(apellido, "apellido");
		this.direccion = requireText(direccion, "direccion");
		this.telefono = requireText(telefono, "telefono");
		this.correo = requireText(correo, "correo");
	}

	public static User create(
			String nombre,
			String apellido,
			String direccion,
			String telefono,
			String correo) {
		return new User(UUID.randomUUID(), nombre, apellido, direccion, telefono, correo);
	}

	public UUID getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public String getDireccion() {
		return direccion;
	}

	public String getTelefono() {
		return telefono;
	}

	public String getCorreo() {
		return correo;
	}

	private static String requireText(String value, String fieldName) {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException(fieldName + " must be provided");
		}
		return value.trim();
	}
}

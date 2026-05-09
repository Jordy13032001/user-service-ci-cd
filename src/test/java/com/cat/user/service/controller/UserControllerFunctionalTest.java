package com.cat.user.service.controller;

import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerFunctionalTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void createsUserThroughVersionedApi() throws Exception {
		mockMvc.perform(post("/api/v1/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "nombre": "Ana",
								  "apellido": "Gomez",
								  "direccion": "Calle 1",
								  "telefono": "0999999999",
								  "correo": "functional.ana@example.com"
								}
								"""))
				.andExpect(status().isCreated())
				.andExpect(header().string(HttpHeaders.LOCATION, notNullValue()))
				.andExpect(jsonPath("$.id", notNullValue()))
				.andExpect(jsonPath("$.nombre").value("Ana"))
				.andExpect(jsonPath("$.apellido").value("Gomez"))
				.andExpect(jsonPath("$.direccion").value("Calle 1"))
				.andExpect(jsonPath("$.telefono").value("0999999999"))
				.andExpect(jsonPath("$.correo").value("functional.ana@example.com"));
	}

	@ParameterizedTest
	@CsvSource({
			"nombre,nombre must be provided",
			"apellido,apellido must be provided",
			"direccion,direccion must be provided",
			"telefono,telefono must be provided",
			"correo,correo must be provided"
	})
	void returnsBadRequestWhenRequiredFieldIsMissing(String field, String message) throws Exception {
		mockMvc.perform(post("/api/v1/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payloadWithout(field)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.field").value(field))
				.andExpect(jsonPath("$.message").value(message));
	}

	@Test
	void returnsBadRequestForBlankRequiredFieldsAndInvalidCorreo() throws Exception {
		mockMvc.perform(post("/api/v1/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "nombre": "",
								  "apellido": "",
								  "direccion": "",
								  "telefono": "",
								  "correo": "invalid-email"
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.field", notNullValue()))
				.andExpect(jsonPath("$.message", notNullValue()));
	}

	@Test
	void returnsBadRequestWhenCorreoAlreadyExists() throws Exception {
		mockMvc.perform(post("/api/v1/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "nombre": "Ana",
								  "apellido": "Gomez",
								  "direccion": "Calle 1",
								  "telefono": "0999999999",
								  "correo": "duplicate@example.com"
								}
								"""))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/api/v1/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "nombre": "Juan",
								  "apellido": "Perez",
								  "direccion": "Calle 2",
								  "telefono": "0888888888",
								  "correo": "DUPLICATE@example.com"
								}
								"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("usuario existente"));
	}

	private static String payloadWithout(String field) {
		return switch (field) {
			case "nombre" -> """
					{
					  "apellido": "Gomez",
					  "direccion": "Calle 1",
					  "telefono": "0999999999",
					  "correo": "missing.nombre@example.com"
					}
					""";
			case "apellido" -> """
					{
					  "nombre": "Ana",
					  "direccion": "Calle 1",
					  "telefono": "0999999999",
					  "correo": "missing.apellido@example.com"
					}
					""";
			case "direccion" -> """
					{
					  "nombre": "Ana",
					  "apellido": "Gomez",
					  "telefono": "0999999999",
					  "correo": "missing.direccion@example.com"
					}
					""";
			case "telefono" -> """
					{
					  "nombre": "Ana",
					  "apellido": "Gomez",
					  "direccion": "Calle 1",
					  "correo": "missing.telefono@example.com"
					}
					""";
			case "correo" -> """
					{
					  "nombre": "Ana",
					  "apellido": "Gomez",
					  "direccion": "Calle 1",
					  "telefono": "0999999999"
					}
					""";
			default -> throw new IllegalArgumentException("Unsupported field: " + field);
		};
	}
}

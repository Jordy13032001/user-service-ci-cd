package com.cat.user.service.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.cat.user.service.dto.CreateUserRequest;
import com.cat.user.service.exception.DuplicateEmailException;
import com.cat.user.service.repository.InMemoryUserRepository;
import org.junit.jupiter.api.Test;

class DefaultUserServiceTest {

	private final UserService userService = new DefaultUserService(new InMemoryUserRepository());

	@Test
	void createsUserWithGeneratedIdAndSubmittedData() {
		var response = userService.create(new CreateUserRequest(
				"Ana",
				"Gomez",
				"Calle 1",
				"0999999999",
				"ana@example.com"));

		assertThat(response.id()).isNotNull();
		assertThat(response.nombre()).isEqualTo("Ana");
		assertThat(response.apellido()).isEqualTo("Gomez");
		assertThat(response.direccion()).isEqualTo("Calle 1");
		assertThat(response.telefono()).isEqualTo("0999999999");
		assertThat(response.correo()).isEqualTo("ana@example.com");
	}

	@Test
	void trimsSubmittedTextValues() {
		var response = userService.create(new CreateUserRequest(
				" Ana ",
				" Gomez ",
				" Calle 1 ",
				" 0999999999 ",
				" ana@example.com "));

		assertThat(response.nombre()).isEqualTo("Ana");
		assertThat(response.apellido()).isEqualTo("Gomez");
		assertThat(response.direccion()).isEqualTo("Calle 1");
		assertThat(response.telefono()).isEqualTo("0999999999");
		assertThat(response.correo()).isEqualTo("ana@example.com");
	}

	@Test
	void rejectsDuplicatedCorreoCaseInsensitively() {
		userService.create(new CreateUserRequest(
				"Ana",
				"Gomez",
				"Calle 1",
				"0999999999",
				"ana@example.com"));

		assertThatThrownBy(() -> userService.create(new CreateUserRequest(
				"Juan",
				"Perez",
				"Calle 2",
				"0888888888",
				"ANA@example.com")))
				.isInstanceOf(DuplicateEmailException.class)
				.hasMessage("usuario existente");
	}
}

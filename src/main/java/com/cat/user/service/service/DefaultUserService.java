package com.cat.user.service.service;

import com.cat.user.service.domain.User;
import com.cat.user.service.dto.CreateUserRequest;
import com.cat.user.service.dto.UserResponse;
import com.cat.user.service.exception.DuplicateEmailException;
import com.cat.user.service.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class DefaultUserService implements UserService {

	private final UserRepository userRepository;

	public DefaultUserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserResponse create(CreateUserRequest request) {
		ensureCorreoIsAvailable(request.correo());
		User user = User.create(
				request.nombre(),
				request.apellido(),
				request.direccion(),
				request.telefono(),
				request.correo());
		return UserResponse.from(userRepository.save(user));
	}

	private void ensureCorreoIsAvailable(String correo) {
		userRepository.findByCorreo(correo)
				.ifPresent(existingUser -> {
					throw new DuplicateEmailException();
				});
	}
}

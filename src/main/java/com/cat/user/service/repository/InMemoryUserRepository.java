package com.cat.user.service.repository;

import com.cat.user.service.domain.User;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUserRepository implements UserRepository {

	private final ConcurrentMap<UUID, User> users = new ConcurrentHashMap<>();

	@Override
	public User save(User user) {
		users.put(user.getId(), user);
		return user;
	}

	@Override
	public Optional<User> findByCorreo(String correo) {
		String normalizedCorreo = normalize(correo);
		return users.values().stream()
				.filter(user -> normalize(user.getCorreo()).equals(normalizedCorreo))
				.findFirst();
	}

	private static String normalize(String correo) {
		return correo == null ? "" : correo.trim().toLowerCase();
	}
}

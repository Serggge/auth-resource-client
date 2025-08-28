package ru.serggge.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.serggge.entity.User;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByIdentifier(UUID identifier);
}
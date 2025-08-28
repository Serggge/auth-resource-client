package ru.serggge.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.serggge.entity.UserCsrfToken;

import java.util.Optional;
import java.util.UUID;

public interface UserCsrfTokenRepository extends JpaRepository<UserCsrfToken, Long> {

    Optional<UserCsrfToken> findByUser_Identifier(UUID identifier);

}

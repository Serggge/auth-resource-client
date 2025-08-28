package ru.serggge.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.serggge.entity.OauthClient;

public interface OauthClientRepository extends JpaRepository<OauthClient, Long> {
}

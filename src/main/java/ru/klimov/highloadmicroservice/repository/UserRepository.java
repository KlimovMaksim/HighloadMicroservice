package ru.klimov.highloadmicroservice.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import ru.klimov.highloadmicroservice.entity.User;

@Repository
public interface UserRepository extends ReactiveCrudRepository<User, Long> {
}

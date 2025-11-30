package de.ait.training.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import de.ait.training.model.User;

import java.util.Optional;

public interface HotelUserRepository extends JpaRepository<User,Long> {
Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}

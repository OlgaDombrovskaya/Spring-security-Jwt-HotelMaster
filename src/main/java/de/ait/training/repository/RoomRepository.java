package de.ait.training.repository;

import de.ait.training.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    // Все доступные номера (available = true)
    List<Room> findByAvailableTrue();
}

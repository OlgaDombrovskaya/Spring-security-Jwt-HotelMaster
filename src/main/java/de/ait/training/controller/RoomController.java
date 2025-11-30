package de.ait.training.controller;

import de.ait.training.model.Room;
import de.ait.training.repository.RoomRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RoomController {

    private final RoomRepository roomRepository;

    public RoomController(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @GetMapping("/rooms")
    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailableTrue();
    }

    @PostMapping("/admin/rooms")
    public ResponseEntity<Room> createRoom(@RequestBody Room room) {
        Room saved = roomRepository.save(room);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/admin/rooms/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long id,
                                           @RequestBody Room updated) {

        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + id));

        room.setRoomNumber(updated.getRoomNumber());
        room.setPricePerNight(updated.getPricePerNight());
        room.setAvailable(updated.isAvailable());

        Room saved = roomRepository.save(room);
        return ResponseEntity.ok(saved);
    }
}


package ticketmanager.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import ticketmanager.entity.Checkin;
import ticketmanager.repository.CheckinRepository;
import ticketmanager.repository.ReservationRepository;

import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/checkins")
@CrossOrigin(origins = "*")
public class CheckinController {

    @Autowired
    private CheckinRepository checkinRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @GetMapping
    public List<Checkin> getAllCheckins() {
        return checkinRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> addCheckin(@RequestBody Checkin checkin) {

        if (checkin.getReservationId() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Reservation ID is required"));
        }

        if (!reservationRepository.existsById(checkin.getReservationId())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Reservation not found"));
        }

        if (checkinRepository.existsByReservationId(checkin.getReservationId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Check-in already exists for this reservation"));
        }

        checkin.setCheckinTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(checkinRepository.save(checkin));
    }
}



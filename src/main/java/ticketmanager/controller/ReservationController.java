
package ticketmanager.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import ticketmanager.entity.Reservation;
import ticketmanager.repository.ReservationRepository;
import ticketmanager.repository.ScheduleRepository;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private ScheduleRepository scheduleRepository;

    // Get all reservations
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    // Add new reservation
    @PostMapping
    public ResponseEntity<?> addReservation(
            @RequestBody Reservation reservation) {

        if (reservation.getScheduleId() == null ||
                !scheduleRepository.existsById(
                        reservation.getScheduleId())) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Schedule not found"));
        }

        if (reservation.getSeatNumber() == null ||
                reservation.getUserId() == null) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "User ID and seat number are required"));
        }

        if (reservationRepository.countBookedSeats(
                reservation.getScheduleId(),
                reservation.getSeatNumber()) > 0) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "This seat is already booked"));
        }

        reservation.setStatus("BOOKED");

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(reservationRepository.save(reservation));
    }

    // Get reservation by ID
    @GetMapping("/{id}")
    public Reservation getReservationById(
            @PathVariable Integer id) {

        return reservationRepository.findById(id).orElse(null);
    }

    // Cancel reservation
    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelReservation(
            @PathVariable Integer id) {

        Reservation reservation = reservationRepository
                .findById(id).orElse(null);

        if (reservation == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Reservation not found"));
        }

        reservation.setStatus("CANCELLED");

        return ResponseEntity.ok(
                reservationRepository.save(reservation));
    }
}



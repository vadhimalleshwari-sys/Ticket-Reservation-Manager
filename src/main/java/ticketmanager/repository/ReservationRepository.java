
package ticketmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ticketmanager.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    @Query(value = "SELECT COUNT(*) FROM reservations WHERE schedule_id = :scheduleId AND seat_number = :seatNumber AND UPPER(status) = 'BOOKED'", nativeQuery = true)
    long countBookedSeats(
            @Param("scheduleId") Integer scheduleId,
            @Param("seatNumber") Integer seatNumber
    );
}


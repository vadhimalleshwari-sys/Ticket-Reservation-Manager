
package ticketmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ticketmanager.entity.Checkin;

public interface CheckinRepository extends JpaRepository<Checkin, Integer> {

    boolean existsByReservationId(Integer reservationId);
}



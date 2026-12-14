
package ticketmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ticketmanager.entity.Bus;

public interface BusRepository extends JpaRepository<Bus, Integer> {
}

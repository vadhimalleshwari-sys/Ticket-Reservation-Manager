
package ticketmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ticketmanager.entity.Workshop;

public interface WorkshopRepository extends JpaRepository<Workshop, Integer> {

}

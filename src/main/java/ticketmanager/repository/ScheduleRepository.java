
package ticketmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ticketmanager.entity.Schedule;

public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {
}


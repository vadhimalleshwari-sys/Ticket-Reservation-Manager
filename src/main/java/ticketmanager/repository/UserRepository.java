
package ticketmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ticketmanager.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}



package ticketmanager.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ticketmanager.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
}

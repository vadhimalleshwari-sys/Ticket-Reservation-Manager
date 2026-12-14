
package ticketmanager.controller;

import org.springframework.web.bind.annotation.*;
import ticketmanager.repository.ReservationRepository;
import ticketmanager.repository.PaymentRepository;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReservationRepository reservationRepository;
    private final PaymentRepository paymentRepository;

    public ReportController(
            ReservationRepository reservationRepository,
            PaymentRepository paymentRepository) {
        this.reservationRepository = reservationRepository;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping
    public Map<String, Object> getReports() {

        Map<String, Object> report = new HashMap<>();

        long totalBookings = reservationRepository.count();

        double totalRevenue = paymentRepository.findAll()
                .stream()
                .filter(payment -> "SUCCESS".equalsIgnoreCase(
                        payment.getPaymentStatus()))
                .mapToDouble(payment -> payment.getAmount().doubleValue())
                .sum();

        long cancelledBookings = reservationRepository.findAll()
                .stream()
                .filter(reservation -> "CANCELLED".equalsIgnoreCase(
                        reservation.getStatus()))
                .count();

        report.put("totalBookings", totalBookings);
        report.put("cancelledBookings", cancelledBookings);
        report.put("activeBookings", totalBookings - cancelledBookings);
        report.put("totalRevenue", totalRevenue);

        return report;
    }
}

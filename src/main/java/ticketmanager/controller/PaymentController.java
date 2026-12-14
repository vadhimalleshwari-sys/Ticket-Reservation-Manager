
package ticketmanager.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import ticketmanager.entity.Payment;
import ticketmanager.repository.PaymentRepository;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    // Get all payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Add payment
    @PostMapping
    public Payment addPayment(@RequestBody Payment payment) {
        return paymentRepository.save(payment);
    }

    // Get payment by ID
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Integer id) {
        return paymentRepository.findById(id).orElse(null);
    }

    // Update payment
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePayment(
            @PathVariable Integer id,
            @RequestBody Payment newPayment) {

        Payment payment = paymentRepository.findById(id).orElse(null);

        if (payment == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Payment not found");
        }

        payment.setAmount(newPayment.getAmount());
        payment.setPaymentMethod(newPayment.getPaymentMethod());
        payment.setPaymentStatus(newPayment.getPaymentStatus());

        return ResponseEntity.ok(paymentRepository.save(payment));
    }

    // Delete payment
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePayment(@PathVariable Integer id) {

        if (!paymentRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Payment not found");
        }

        paymentRepository.deleteById(id);

        return ResponseEntity.ok("Payment deleted successfully");
    }
}



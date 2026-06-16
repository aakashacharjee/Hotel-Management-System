package com.hotelmanagement.service.payment;

import com.hotelmanagement.repo.PaymentRepository;
import com.hotelmanagement.entity.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;  // Repository for managing Payment entities

    /**
     * Save a Payment entity to the database.
     *
     * @param payment Payment entity to be saved
     */
    @Override
    public void savePayment(Payment payment) {
        paymentRepository.save(payment);  // Save the Payment entity
    }

    /**
     * Retrieve all Payment entities from the database.
     *
     * @return List of all Payment entities
     */
    @Override
    public List<Payment> getAll() {
        return paymentRepository.findAll();  // Retrieve all Payment entities
    }

    /**
     * Retrieve a Payment entity by its ID.
     *
     * @param id ID of the Payment entity to be retrieved
     * @return Payment entity with the specified ID, or null if not found
     */
    @Override
    public Payment getPaymentById(int id) {
        Optional<Payment> payment = paymentRepository.findById(id);  // Find Payment entity by ID
        return payment.orElse(null);  // Return Payment entity or null if not found
    }

    /**
     * Retrieve Payment entities by their status.
     *
     * @param status Status of the Payment entities to be retrieved
     * @return List of Payment entities with the specified status
     */
    @Override
    public List<Payment> getPaymentByStatus(String status) {
        return paymentRepository.findByPaymentStatus(status);  // Retrieve Payments with the specified status
    }

    /**
     * Calculate the total revenue from all Payment entities.
     *
     * @param payment Payment entity (parameter is unused here)
     * @return Total revenue as a BigDecimal
     */
    @Override
    public BigDecimal totalRevenue(Payment payment) {
        return getAll().stream()  // Stream through all Payment entities
                .map(Payment::getAmount)  // Extract the amount from each Payment
                .reduce(BigDecimal.ZERO, BigDecimal::add);  // Sum up all amounts to get total revenue
    }

    /**
     * Delete a Payment entity by its ID.
     *
     * @param id ID of the Payment entity to be deleted
     */
    @Override
    public void deleteById(int id) {
        paymentRepository.deleteById(id);  // Delete Payment entity by ID
    }

    /**
     * Check if a Payment entity exists in the database with the same amount, payment date, and reservation.
     *
     * @param payment Payment entity to check for existence
     * @return true if the Payment exists, false otherwise
     */
    @Override
    public boolean existsPayment(Payment payment) {
        return paymentRepository.existsByAmountAndPaymentDateAndReservation(
                payment.getAmount(), payment.getPaymentDate(), payment.getReservation());  // Check for existence
    }
}

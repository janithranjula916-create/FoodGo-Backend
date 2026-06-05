package com.nibm.foodordering.repository;

import com.nibm.foodordering.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
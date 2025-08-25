package com.hrm.payment_service.repository;

import com.hrm.payment_service.Entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<PaymentEntity,Integer> {

}

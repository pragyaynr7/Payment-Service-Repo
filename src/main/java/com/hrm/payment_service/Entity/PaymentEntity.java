package com.hrm.payment_service.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="Payment")
public class PaymentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int id;
    int employeeId;
    String payBank;
    long compensationAmount;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getPayBank() {
        return payBank;
    }

    public void setPayBank(String payBank) {
        this.payBank = payBank;
    }

    public long getCompensationAmount() {
        return compensationAmount;
    }

    public void setCompensationAmount(long compensationAmount) {
        this.compensationAmount = compensationAmount;
    }
}

package org.example.entity;

import org.example.enumClass.PaymentStatus;

public class Payment {

    public String paymentId;
    public Booking booking;
    public PaymentStatus status;

    public Payment(String paymentId, Booking booking, PaymentStatus status) {
        this.paymentId = paymentId;
        this.booking = booking;
        this.status = status;
    }
}

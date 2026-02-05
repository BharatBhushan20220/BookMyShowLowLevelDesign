package org.example.service;

import org.example.entity.Booking;
import org.example.entity.Payment;
import org.example.enumClass.PaymentStatus;

import java.util.UUID;

public class PaymentService {

    public Payment makePayment(Booking booking){
        return new Payment(UUID.randomUUID().toString(),booking, PaymentStatus.SUCCESS);
    }
}

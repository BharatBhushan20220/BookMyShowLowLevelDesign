package org.example.service;

import org.example.entity.Booking;
import org.example.entity.Payment;
import org.example.entity.Show;
import org.example.entity.User;
import org.example.enumClass.BookingStatus;
import org.example.enumClass.PaymentStatus;

import java.util.List;
import java.util.UUID;

public class BookingService {

    SeatAvailabilityService seatAvailabilityService=new SeatAvailabilityService();
    PaymentService paymentService=new PaymentService();

    public Booking createbooking(User user, Show show, List<String> seatId){
        boolean locked=seatAvailabilityService.lockSeat(show,seatId);
        if(!locked){
            throw new RuntimeException("Seat is not available for this seatId :: "+seatId);
        }

        double amount=seatId.size()*200;
        Booking booking=new Booking(UUID.randomUUID().toString(),user,show,seatId,amount);
        Payment payment = paymentService.makePayment(booking);

        if(payment.status== PaymentStatus.SUCCESS){
            seatAvailabilityService.confirmSeats(show,seatId);
            booking.status=BookingStatus.BOOKED;
        }else{
            seatAvailabilityService.releaseSeats(show,seatId);
            booking.status=BookingStatus.CANCELLED;
        }
        return booking;
    }
}

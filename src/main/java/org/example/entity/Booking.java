package org.example.entity;

import org.example.enumClass.BookingStatus;

import java.util.List;

public class Booking {

    public String bookingId;
    public User user;
    public Show show;
    public List<String> seatId;
    public BookingStatus status;
    public double amount;

    public Booking(String bookingId, User user, Show show, List<String> seatId, double amount) {
        this.bookingId = bookingId;
        this.user = user;
        this.show = show;
        this.seatId = seatId;
        this.status = BookingStatus.CREATED;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", user=" + user +
                ", show=" + show +
                ", seatId=" + seatId +
                ", status=" + status +
                ", amount=" + amount +
                '}';
    }
}

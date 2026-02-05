package org.example.entity;

import org.example.enumClass.SeatType;

public class Seat {

    public String seatId;
    public SeatType seatType;

    public Seat(String seatId, SeatType seatType) {
        this.seatId = seatId;
        this.seatType = seatType;
    }
}

package org.example.service;

import org.example.entity.Show;
import org.example.enumClass.SeatStatus;

import java.util.List;

public class SeatAvailabilityService {
    public synchronized boolean lockSeat(Show show, List<String> seatId){
        for(String seat:seatId) {
            if (show.seatStatusMap.get(seat) != SeatStatus.AVAILABLE) {
                return false;
            }
        }
        for(String seat:seatId){
            show.seatStatusMap.put(seat,SeatStatus.LOCKED);
        }
        return true;
    }

    //confirmSeats
    //releaseSeats
    public synchronized void confirmSeats(Show show, List<String> seatId) {
        for (String seat : seatId) {
            show.seatStatusMap.put(seat, SeatStatus.BOOKED);
        }
    }

    public synchronized void releaseSeats(Show show,List<String> seatId){
        for(String seat:seatId){
            show.seatStatusMap.put(seat,SeatStatus.AVAILABLE);
        }
    }
}

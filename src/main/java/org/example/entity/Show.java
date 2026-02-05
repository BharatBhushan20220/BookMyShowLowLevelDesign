package org.example.entity;

import org.example.enumClass.SeatStatus;

import java.util.HashMap;
import java.util.Map;

public class Show {

    String showId;
    Movie movie;
    Screen screen;

    public Map<String, SeatStatus> seatStatusMap=new HashMap<>();

    public Show(String showId, Movie movie, Screen screen) {
        this.showId = showId;
        this.movie = movie;
        this.screen = screen;

        for(Seat seat:screen.seats){
            seatStatusMap.put(seat.seatId, SeatStatus.AVAILABLE);
        }
    }

    @Override
    public String toString() {
        return "Show{" +
                "showId='" + showId + '\'' +
                ", movie=" + movie +
                ", screen=" + screen +
                ", seatStatusMap=" + seatStatusMap +
                '}';
    }
}

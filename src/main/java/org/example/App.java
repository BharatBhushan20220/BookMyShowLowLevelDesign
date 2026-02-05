package org.example;

import org.example.entity.*;
import org.example.enumClass.SeatType;
import org.example.service.BookingService;

import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Application started :: " );
        System.out.println("------------------------------------------------------------");

        City city=new City("C1","Bangalore");
        Movie movie=new Movie("M1","Inception",150);
        Screen screen=new Screen("S1");
        screen.seats.add(new Seat("A1",SeatType.GOLD));
        screen.seats.add(new Seat("A2",SeatType.GOLD));

        Show show=new Show("SHOW1",movie,screen);
        User user=new User("U1","Bharat");

        BookingService bookingService=new BookingService();
        Booking booking = bookingService.createbooking(user, show, Arrays.asList("A1", "A2"));

        System.out.println("Booking Status :: "+booking.status);
        System.out.println(booking);
    }
}

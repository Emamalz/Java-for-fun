/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LibraryBooking {
    public static void main(String[] args) {
        // Single thread to handle bookings one at a time
        ExecutorService booking = Executors.newSingleThreadExecutor();
        
        // Submit booking requests
        booking.submit(() -> System.out.println("Booking room for Alice"));
        booking.submit(() -> System.out.println("Booking room for Bob"));
        booking.submit(() -> System.out.println("Booking room for Charlie"));
        
        // Always shutdown
        booking.shutdown();
    }
}
package com.ankur.Main;
import com.ankur.Entity.Booking;
import com.ankur.Service.BookingService;
import java.math.BigDecimal;
import java.util.Scanner;
public class TestBookingService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        System.out.println("===== CREATE BOOKING =====");

        System.out.print("Enter Passenger ID: ");
        Long passengerId = sc.nextLong();

        System.out.print("Enter Total Amount: ");
        BigDecimal amount = sc.nextBigDecimal();

        try {
            Booking booking = service.createPendingBooking(
                    passengerId,
                    amount
            );

            System.out.println("\n===== FINAL BOOKING DETAILS =====");
            System.out.println("ID: " + booking.getBookingId());
            System.out.println("PNR: " + booking.getPnr());
            System.out.println("Amount: " + booking.getTotalAmount());
            System.out.println("Status: " + booking.getStatus());

        } catch (Exception e) {
            System.out.println("Booking creation failed: " + e.getMessage());
        }


    }
}

package com.ankur.Main;
import com.ankur.Service.CancellationService;
import java.util.Scanner;
public class TestCancellationService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CancellationService service = new CancellationService();
        System.out.println("TICKET CANCELLATION");

        System.out.print("Enter Booking ID to cancel: ");
        Long bookingId = sc.nextLong();

        try {
            service.cancelTicket(bookingId);
            System.out.println("Cancellation request processed.");
        } catch (Exception e) {
            System.out.println("Cancellation failed: " + e.getMessage());
        }


    }
}

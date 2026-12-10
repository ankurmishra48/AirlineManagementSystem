
package com.ankur.Main;

import com.ankur.Service.PaymentService;
import java.util.Scanner;

public class TestPaymentService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PaymentService paymentService = new PaymentService();

        System.out.println("PAYMENT PROCESSING");
        System.out.println("1. Card Payment");
        System.out.println("2. UPI Payment");

        System.out.print("Choose Payment Method: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Booking ID: ");
        Long bookingId = sc.nextLong();
        sc.nextLine();

        try {
            switch (choice) {

                case 1:
                    System.out.print("Enter Card Details: ");
                    String cardDetails = sc.nextLine();

                    paymentService.processCardPayment(
                            bookingId,
                            cardDetails
                    );
                    break;

                case 2:
                    System.out.print("Enter UPI ID: ");
                    String upiId = sc.nextLine();

                    paymentService.processUpiPayment(
                            bookingId,
                            upiId
                    );
                    break;

                default:
                    System.out.println("Invalid payment option!");
            }

        } catch (Exception e) {
            System.out.println("Payment failed: " + e.getMessage());
        }

    }
}

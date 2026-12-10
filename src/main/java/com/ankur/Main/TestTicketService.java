package com.ankur.Main;
import com.ankur.Service.TicketService;
import java.util.Scanner;
public class TestTicketService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketService service = new TicketService();
        System.out.println("ADD ADD-ONS TO TICKET ");

        System.out.print("Enter Ticket ID: ");
        Long ticketId = sc.nextLong();

        System.out.print("How many Add-ons do you want to add? ");
        int count = sc.nextInt();

        try {
            for (int i = 1; i <= count; i++) {

                System.out.print("Enter Add-on ID " + i + ": ");
                Long addOnId = sc.nextLong();

                service.addAddOnToTicket(ticketId, addOnId);
            }

            System.out.println("\nAdd-on operations completed.");

        } catch (Exception e) {
            System.out.println("Error adding add-on: " + e.getMessage());
        }


    }
}

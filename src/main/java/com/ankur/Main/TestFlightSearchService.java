package com.ankur.Main;
import com.ankur.Service.FlightSearchService;
import com.ankur.Entity.Flight;
import com.ankur.Entity.Seat;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
public class TestFlightSearchService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FlightSearchService service = new FlightSearchService();
        System.out.println("FLIGHT SEARCH");

        System.out.print("Enter Source Airport Code: ");
        String source = sc.nextLine().trim().toUpperCase();

        System.out.print("Enter Destination Airport Code: ");
        String destination = sc.nextLine().trim().toUpperCase();

        System.out.print("Enter Travel Date (yyyy-MM-dd): ");
        LocalDate travelDate = LocalDate.parse(sc.nextLine().trim());

        try {
            List<Flight> flights = service.searchFlights(
                    source,
                    destination,
                    travelDate
            );

            service.displayFlights(flights);

            if (!flights.isEmpty()) {

                System.out.print("\nEnter Flight ID to check available seats: ");
                Long flightId = Long.parseLong(sc.nextLine().trim());

                List<Seat> availableSeats =
                        service.getAvailableSeats(flightId);

                System.out.println("\n AVAILABLE SEATS ");

                if (availableSeats.isEmpty()) {
                    System.out.println("No available seats.");
                } else {
                    for (Seat seat : availableSeats) {
                        System.out.println(
                                seat.getSeatNo() + " - " +
                                        seat.getCabinClass()
                        );
                    }
                }
            } else {
                System.out.println("No flights found for the given details.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }


    }
}

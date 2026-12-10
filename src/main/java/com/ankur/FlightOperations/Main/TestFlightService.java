
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Flight;
import com.ankur.FlightOperations.Service.FlightService;
import com.ankur.Util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class TestFlightService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FlightService flightService = new FlightService();

        try {
            System.out.println("===== ALL FLIGHTS =====");

            List<Flight> flights = flightService.getAllFlights();

            if (flights.isEmpty()) {
                System.out.println("No flights found. Add a flight first.");
                return;
            }

            for (Flight f : flights) {
                System.out.println(
                        "Flight ID: " + f.getFlightId() +
                                ", Flight No: " + f.getFlightNo() +
                                ", Status: " + f.getStatus()
                );
            }

            System.out.print("\nEnter Flight ID to fetch: ");
            Long flightId = sc.nextLong();
            sc.nextLine();

            Flight flight = flightService.getFlightById(flightId);

            if (flight != null) {

                System.out.println("\n===== FLIGHT DETAILS =====");
                System.out.println("Flight ID: " + flight.getFlightId());
                System.out.println("Flight No: " + flight.getFlightNo());
                System.out.println("Status: " + flight.getStatus());

                System.out.print("\nEnter New Flight Status: ");
                String newStatus = sc.nextLine().trim().toUpperCase();

                flight.setStatus(newStatus);
                flightService.updateFlight(flight);

                System.out.println("\nFlight updated successfully!");

                // Optional deletion:
                // flightService.deleteFlight(flightId);

            } else {
                System.out.println("Flight not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

            HibernateUtil.getEntityManagerFactory().close();
        }
    }
}


package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Aircraft;
import com.ankur.FlightOperations.Service.AircraftService;
import com.ankur.Util.HibernateUtil;

import java.util.List;
import java.util.Scanner;

public class TestAircraftService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AircraftService aircraftService = new AircraftService();

        try {
            System.out.println("ADD AIRCRAFT ");

            Aircraft aircraft = new Aircraft();

            System.out.print("Enter Registration Number: ");
            aircraft.setRegistrationNo(sc.nextLine());

            System.out.print("Enter Aircraft Model: ");
            aircraft.setModel(sc.nextLine());

            System.out.print("Enter Total Capacity: ");
            aircraft.setCapacity(sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Aircraft Status: ");
            aircraft.setStatus(sc.nextLine());

            aircraftService.addAircraft(aircraft);

            System.out.println("\nAircraft added successfully!");

            System.out.println("\n===== ALL AIRCRAFT =====");

            List<Aircraft> aircraftList =
                    aircraftService.getAllAircraft();

            for (Aircraft a : aircraftList) {
                System.out.println(
                        "ID: " + a.getAircraftId() +
                                ", Registration: " + a.getRegistrationNo() +
                                ", Model: " + a.getModel() +
                                ", Capacity: " + a.getCapacity() +
                                ", Status: " + a.getStatus()
                );
            }

            System.out.print("\nEnter Aircraft ID to fetch: ");
            Long aircraftId = sc.nextLong();
            sc.nextLine();

            Aircraft fetchedAircraft =
                    aircraftService.getAircraftById(aircraftId);

            if (fetchedAircraft != null) {

                System.out.println("\n===== FETCHED AIRCRAFT =====");
                System.out.println("Registration: " +
                        fetchedAircraft.getRegistrationNo());
                System.out.println("Model: " +
                        fetchedAircraft.getModel());
                System.out.println("Status: " +
                        fetchedAircraft.getStatus());

                System.out.print("\nEnter New Status: ");
                String newStatus = sc.nextLine();

                fetchedAircraft.setStatus(newStatus);

                aircraftService.updateAircraft(fetchedAircraft);

                System.out.println("Aircraft updated successfully!");

                // Optional deletion
                // aircraftService.deleteAircraft(aircraftId);

            } else {
                System.out.println("Aircraft not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

            HibernateUtil.getEntityManagerFactory().close();
        }
    }
}

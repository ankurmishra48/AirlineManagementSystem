
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Airport;
import com.ankur.FlightOperations.Entity.Gate;
import com.ankur.FlightOperations.Service.GateService;
import com.ankur.Util.HibernateUtil;

import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Scanner;

public class TestGateService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GateService gateService = new GateService();

        try {
            System.out.println("===== ADD GATE =====");

            System.out.print("Enter Airport Code: ");
            String airportCode = sc.nextLine().trim().toUpperCase();

            EntityManager em = HibernateUtil
                    .getEntityManagerFactory()
                    .createEntityManager();

            Airport airport;

            try {
                airport = em.find(Airport.class, airportCode);
            } finally {
                em.close();
            }

            if (airport == null) {
                System.out.println("Airport not found. Add the airport first.");
                return;
            }

            Gate gate = new Gate();

            System.out.print("Enter Gate Number: ");
            gate.setGateNo(sc.nextLine());

            System.out.print("Enter Gate Status: ");
            gate.setStatus(sc.nextLine().trim().toUpperCase());

            gate.setAirport(airport);

            gateService.addGate(gate);

            System.out.println("\nGate added successfully!");

            System.out.println("\n===== ALL GATES =====");

            List<Gate> gates = gateService.getAllGates();

            for (Gate g : gates) {
                System.out.println(
                        "Gate ID: " + g.getGateId() +
                                ", Gate No: " + g.getGateNo() +
                                ", Status: " + g.getStatus()
                );
            }

            System.out.print("\nEnter Gate ID to fetch: ");
            Long gateId = sc.nextLong();
            sc.nextLine();

            Gate fetchedGate = gateService.getGateById(gateId);

            if (fetchedGate != null) {

                System.out.println("\n===== FETCHED GATE =====");
                System.out.println("Gate No: " + fetchedGate.getGateNo());
                System.out.println("Status: " + fetchedGate.getStatus());

                System.out.print("\nEnter New Gate Status: ");
                String newStatus = sc.nextLine().trim().toUpperCase();

                fetchedGate.setStatus(newStatus);
                gateService.updateGate(fetchedGate);

                System.out.println("Gate updated successfully!");

                System.out.print("\nDo you want to delete this gate? (yes/no): ");
                String choice = sc.nextLine();

                if (choice.equalsIgnoreCase("yes")) {
                    gateService.deleteGate(gateId);
                    System.out.println("Gate deleted successfully!");
                }

            } else {
                System.out.println("Gate not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

            HibernateUtil.getEntityManagerFactory().close();
        }
    }
}

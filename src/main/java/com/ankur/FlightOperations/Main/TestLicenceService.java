
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Licence;
import com.ankur.FlightOperations.Entity.Pilot;
import com.ankur.FlightOperations.Service.LicenceService;
import com.ankur.Util.HibernateUtil;

import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class TestLicenceService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LicenceService licenceService = new LicenceService();

        try {
            System.out.println("===== ADD PILOT LICENCE =====");

            System.out.print("Enter Pilot ID: ");
            Long pilotId = sc.nextLong();
            sc.nextLine();

            EntityManager em = HibernateUtil
                    .getEntityManagerFactory()
                    .createEntityManager();

            Pilot pilot;

            try {
                pilot = em.find(Pilot.class, pilotId);
            } finally {
                em.close();
            }

            if (pilot == null) {
                System.out.println("Pilot not found!");
                return;
            }

            System.out.print("Enter Aircraft Model: ");
            String aircraftModel = sc.nextLine();

            System.out.print("Enter Expiry Date (yyyy-MM-dd): ");
            LocalDate expiryDate = LocalDate.parse(sc.nextLine());

            Licence licence = new Licence(
                    aircraftModel,
                    expiryDate
            );

            licence.setPilot(pilot);

            licenceService.addLicence(licence);

            System.out.println("\nLicence added successfully!");

            System.out.println("\n===== ALL LICENCES =====");

            List<Licence> licences =
                    licenceService.getAllLicences();

            for (Licence l : licences) {
                System.out.println(
                        "ID: " + l.getLicenceId() +
                                ", Aircraft: " + l.getAircraftModel() +
                                ", Expiry: " + l.getExpiryDate()
                );
            }

            System.out.print("\nEnter Licence ID to fetch: ");
            Long licenceId = sc.nextLong();
            sc.nextLine();

            Licence fetchedLicence =
                    licenceService.getLicenceById(licenceId);

            if (fetchedLicence != null) {

                System.out.println("\n===== FETCHED LICENCE =====");
                System.out.println(fetchedLicence);

                System.out.print("\nEnter New Expiry Date (yyyy-MM-dd): ");
                LocalDate newExpiryDate =
                        LocalDate.parse(sc.nextLine());

                fetchedLicence.setExpiryDate(newExpiryDate);

                licenceService.updateLicence(fetchedLicence);

                System.out.println("Licence updated successfully!");

            } else {
                System.out.println("Licence not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

            HibernateUtil.getEntityManagerFactory().close();
        }
    }
}

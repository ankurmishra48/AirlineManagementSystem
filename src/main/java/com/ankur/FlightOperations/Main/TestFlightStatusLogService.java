
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Flight;
import com.ankur.FlightOperations.Entity.FlightStatusLog;
import com.ankur.FlightOperations.Service.FlightStatusLogService;
import com.ankur.Util.HibernateUtil;

import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class TestFlightStatusLogService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FlightStatusLogService service = new FlightStatusLogService();

        EntityManager em = HibernateUtil
                .getEntityManagerFactory()
                .createEntityManager();

        try {
            System.out.println("===== ADD FLIGHT STATUS LOG =====");

            System.out.print("Enter Flight ID: ");
            Long flightId = sc.nextLong();
            sc.nextLine();

            Flight flight = em.find(Flight.class, flightId);

            if (flight == null) {
                System.out.println("Flight not found!");
                return;
            }

            System.out.print("Enter Flight Status: ");
            String status = sc.nextLine().trim().toUpperCase();

            System.out.print("Enter Remarks: ");
            String remarks = sc.nextLine();

            FlightStatusLog log = new FlightStatusLog(
                    status,
                    remarks,
                    LocalDateTime.now()
            );

            log.setFlight(flight);

            service.addStatusLog(log);

            System.out.println("Status Log added successfully!");

        } finally {
            em.close();
        }

        System.out.println("\n===== ALL FLIGHT STATUS LOGS =====");

        List<FlightStatusLog> logs = service.getAllStatusLogs();

        for (FlightStatusLog l : logs) {
            System.out.println(
                    "ID: " + l.getLogId()
                            + " | Status: " + l.getStatus()
                            + " | Remarks: " + l.getRemarks()
                            + " | Changed At: " + l.getChangedAt()
            );
        }

        System.out.print("\nEnter Status Log ID to fetch: ");
        Long logId = sc.nextLong();

        FlightStatusLog existing = service.getStatusLogById(logId);

        if (existing != null) {
            System.out.println("\n===== STATUS LOG FOUND =====");
            System.out.println(existing);

            // Optional deletion:
            // service.deleteStatusLog(logId);

        } else {
            System.out.println("Status Log not found!");
        }


    }
}

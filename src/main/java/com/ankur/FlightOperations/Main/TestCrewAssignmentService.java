
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.CrewAssignment;
import com.ankur.FlightOperations.Entity.Employee;
import com.ankur.FlightOperations.Entity.Flight;
import com.ankur.FlightOperations.Service.CrewAssignmentService;
import com.ankur.Util.HibernateUtil;

import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Scanner;

public class TestCrewAssignmentService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CrewAssignmentService service = new CrewAssignmentService();

        Long assignmentId = null;

        EntityManager em = HibernateUtil
                .getEntityManagerFactory()
                .createEntityManager();

        try {
            System.out.println("===== CREATE CREW ASSIGNMENT =====");

            System.out.print("Enter Flight ID: ");
            Long flightId = sc.nextLong();

            System.out.print("Enter Employee ID: ");
            Integer employeeId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Crew Role (PILOT/CAPTAIN/CABIN_CREW): ");
            String role = sc.nextLine().trim().toUpperCase();

            Flight flight = em.find(Flight.class, flightId);
            Employee employee = em.find(Employee.class, employeeId);

            if (flight == null || employee == null) {
                System.out.println("Flight or Employee not found!");
                return;
            }

            CrewAssignment assignment = new CrewAssignment();
            assignment.setFlight(flight);
            assignment.setEmployee(employee);
            assignment.setRole(role);

            service.addAssignment(assignment);

            assignmentId = assignment.getAssignmentId();

            System.out.println("Assignment added successfully!");

        } finally {
            em.close();
        }

        System.out.println("\n===== ALL CREW ASSIGNMENTS =====");

        List<CrewAssignment> assignments =
                service.getAllAssignments();

        for (CrewAssignment ca : assignments) {
            System.out.println(
                    "ID: " + ca.getAssignmentId() +
                            " | Role: " + ca.getRole()
            );
        }

        System.out.print("\nEnter Assignment ID to fetch: ");
        Long searchId = sc.nextLong();
        sc.nextLine();

        CrewAssignment existing =
                service.getAssignmentById(searchId);

        if (existing != null) {

            System.out.println("\n===== ASSIGNMENT FOUND =====");
            System.out.println(existing);

            System.out.print("\nEnter New Role: ");
            String newRole = sc.nextLine().trim().toUpperCase();

            existing.setRole(newRole);
            service.updateAssignment(existing);

            System.out.println("\n===== AFTER UPDATE =====");
            System.out.println(service.getAssignmentById(searchId));

            // Optional deletion:
            // service.deleteAssignment(searchId);

        } else {
            System.out.println("Assignment not found!");
        }


    }
}

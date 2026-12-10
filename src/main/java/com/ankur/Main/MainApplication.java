
package com.ankur.Main;

import com.ankur.FlightOperations.Main.TestAircraftService;
import com.ankur.FlightOperations.Main.TestCrewAssignmentService;
import com.ankur.FlightOperations.Main.TestEmployeeService;
import com.ankur.FlightOperations.Main.TestFlightService;
import com.ankur.FlightOperations.Main.TestFlightStatusLogService;
import com.ankur.FlightOperations.Main.TestGateService;
import com.ankur.FlightOperations.Main.TestLicenceService;
import com.ankur.FlightOperations.Main.TestMaintenanceRecordService;
import com.ankur.FlightOperations.Main.TestTrainingService;

import java.util.Scanner;

public class MainApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n====================================");
            System.out.println("       AIRLINE MANAGEMENT SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Booking Service");
            System.out.println("2. Cancellation Service");
            System.out.println("3. Flight Search Service");
            System.out.println("4. Payment Service");
            System.out.println("5. Ticket Service");

            System.out.println("6. Aircraft Service");
            System.out.println("7. Crew Assignment Service");
            System.out.println("8. Employee Service");
            System.out.println("9. Flight Service");
            System.out.println("10. Flight Status Log Service");
            System.out.println("11. Gate Service");
            System.out.println("12. Licence Service");
            System.out.println("13. Maintenance Record Service");
            System.out.println("14. Training Service");

            System.out.println("0. Exit");

            System.out.println("====================================");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    TestBookingService.main(new String[]{});
                    break;

                case 2:
                    TestCancellationService.main(new String[]{});
                    break;

                case 3:
                    TestFlightSearchService.main(new String[]{});
                    break;

                case 4:
                    TestPaymentService.main(new String[]{});
                    break;

                case 5:
                    TestTicketService.main(new String[]{});
                    break;

                case 6:
                    TestAircraftService.main(new String[]{});
                    break;

                case 7:
                    TestCrewAssignmentService.main(new String[]{});
                    break;

                case 8:
                    TestEmployeeService.main(new String[]{});
                    break;

                case 9:
                    TestFlightService.main(new String[]{});
                    break;

                case 10:
                    TestFlightStatusLogService.main(new String[]{});
                    break;

                case 11:
                    TestGateService.main(new String[]{});
                    break;

                case 12:
                    TestLicenceService.main(new String[]{});
                    break;

                case 13:
                    TestMaintenanceRecordService.main(new String[]{});
                    break;

                case 14:
                    TestTrainingService.main(new String[]{});
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using Airline Management System!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}

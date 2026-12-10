
package com.ankur.FlightOperations.Main;

import com.ankur.FlightOperations.Entity.Training;
import com.ankur.FlightOperations.Service.TrainingService;

import java.util.List;
import java.util.Scanner;

public class TestTrainingService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TrainingService service = new TrainingService();

        try {
            System.out.println("===== ADD TRAINING =====");

            Training training = new Training();

            System.out.print("Enter Training Title: ");
            training.setTitle(sc.nextLine());

            System.out.print("Enter Training Duration (days): ");
            training.setDurationDays(sc.nextInt());

            service.addTraining(training);

            System.out.println("\nTraining added successfully!");

            System.out.println("\n===== ALL TRAININGS =====");

            List<Training> trainings = service.getAllTrainings();

            for (Training t : trainings) {
                System.out.println(
                        "ID: " + t.getTrainingId()
                                + " | Title: " + t.getTitle()
                                + " | Duration: " + t.getDurationDays() + " days"
                );
            }

            System.out.print("\nEnter Training ID to fetch: ");
            Long id = sc.nextLong();
            sc.nextLine();

            Training existing = service.getTrainingById(id);

            if (existing != null) {

                System.out.println("\n===== TRAINING FOUND =====");
                System.out.println("Title: " + existing.getTitle());
                System.out.println("Duration: " + existing.getDurationDays());

                System.out.print("\nEnter New Duration (days): ");
                int newDuration = sc.nextInt();

                existing.setDurationDays(newDuration);

                service.updateTraining(existing);

                System.out.println("\nTraining updated successfully!");

                // Optional deletion:
                // service.deleteTraining(id);

            } else {
                System.out.println("Training not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {

        }
    }
}

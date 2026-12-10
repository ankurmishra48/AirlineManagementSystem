
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.TrainingDAO;
import com.ankur.FlightOperations.Entity.Training;

import java.util.List;

public class TrainingService {

    private final TrainingDAO trainingDAO = new TrainingDAO();

    public void addTraining(Training training) {

        if (training == null) {
            throw new IllegalArgumentException("Training cannot be null");
        }

        if (training.getTitle() == null || training.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Training title is required");
        }

        if (training.getDurationDays() <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero");
        }

        trainingDAO.saveTraining(training);
    }

    public Training getTrainingById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid Training ID");
        }

        return trainingDAO.getTrainingById(id);
    }

    public List<Training> getAllTrainings() {
        return trainingDAO.getAllTrainings();
    }
    public void updateTraining(Training training) {
        if (training == null || training.getTrainingId() == null) {
            throw new IllegalArgumentException("Invalid Training details");
        }
        if (training.getTitle() == null || training.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Training title is required");
        }

        if (training.getDurationDays() <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero");
        }

        trainingDAO.updateTraining(training);
    }
    public void deleteTraining(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid Training ID");
        }

        trainingDAO.deleteTraining(id);
    }
}


package com.ankur.FlightOperations.Entity;

import jakarta.persistence.*;

@Entity(name = "FlightTraining")
@Table(name = "fo_trainings")
public class Training {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "training_id")
    private Long trainingId;

    @Column(nullable = false)
    private String title;

    @Column(name = "duration_days", nullable = false)
    private int durationDays;

    public Training() {
    }

    public Training(String title, int durationDays) {
        this.title = title;
        this.durationDays = durationDays;
    }

    public Long getTrainingId() {
        return trainingId;
    }

    public void setTrainingId(Long trainingId) {
        this.trainingId = trainingId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    @Override
    public String toString() {
        return "Training{" +
                "trainingId=" + trainingId +
                ", title='" + title + '\'' +
                ", durationDays=" + durationDays +
                '}';
    }
}

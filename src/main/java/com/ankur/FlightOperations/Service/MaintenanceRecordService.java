
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.MaintenanceRecordDAO;
import com.ankur.FlightOperations.Entity.MaintenanceRecord;

import java.util.List;

public class MaintenanceRecordService {

    private final MaintenanceRecordDAO dao =  new MaintenanceRecordDAO();

    public void addMaintenanceRecord(MaintenanceRecord record) {

        if (record == null) {
            throw new IllegalArgumentException(
                    "Maintenance Record cannot be null");
        }

        if (record.getAircraft() == null) {
            throw new IllegalArgumentException(
                    "Aircraft is required");
        }

        if (record.getMaintenanceType() == null ||
                record.getMaintenanceType().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Maintenance type is required");
        }

        if (record.getDescription() == null ||
                record.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Description is required");
        }

        if (record.getMaintenanceDate() == null) {
            throw new IllegalArgumentException(
                    "Maintenance date is required");
        }

        if (record.getStatus() == null ||
                record.getStatus().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Status is required");
        }

        if (record.getNextMaintenanceDate() != null &&
                record.getNextMaintenanceDate()
                        .isBefore(record.getMaintenanceDate())) {
            throw new IllegalArgumentException(
                    "Next maintenance date cannot be before maintenance date");
        }

        dao.saveMaintenanceRecord(record);
    }
    public MaintenanceRecord getMaintenanceRecordById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid Maintenance ID");
        }
        return dao.getMaintenanceRecordById(id);
    }
    public List<MaintenanceRecord> getAllMaintenanceRecords() {
        return dao.getAllMaintenanceRecords();
    }

    public void updateMaintenanceRecord(MaintenanceRecord record) {

        if (record == null ||
                record.getMaintenanceId() == null) {
            throw new IllegalArgumentException(
                    "Invalid Maintenance Record");
        }

        if (record.getAircraft() == null) {
            throw new IllegalArgumentException(
                    "Aircraft is required");
        }

        if (record.getMaintenanceType() == null ||
                record.getMaintenanceType().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Maintenance type is required");
        }

        if (record.getDescription() == null ||
                record.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Description is required");
        }

        if (record.getMaintenanceDate() == null) {
            throw new IllegalArgumentException(
                    "Maintenance date is required");
        }

        if (record.getStatus() == null ||
                record.getStatus().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Status is required");
        }

        if (record.getNextMaintenanceDate() != null &&
                record.getNextMaintenanceDate()
                        .isBefore(record.getMaintenanceDate())) {
            throw new IllegalArgumentException(
                    "Invalid next maintenance date");
        }

        dao.updateMaintenanceRecord(record);
    }
    public void deleteMaintenanceRecord(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid Maintenance ID");
        }

        dao.deleteMaintenanceRecord(id);
    }
}

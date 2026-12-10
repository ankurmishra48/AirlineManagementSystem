
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.FlightStatusLogDAO;
import com.ankur.FlightOperations.Entity.FlightStatusLog;

import java.util.List;

public class FlightStatusLogService {

    private final FlightStatusLogDAO dao = new FlightStatusLogDAO();

    public void addStatusLog(FlightStatusLog log) {
        if (log == null) {
            throw new IllegalArgumentException(
                    "Status Log cannot be null");
        }
        if (log.getFlight() == null) {
            throw new IllegalArgumentException(
                    "Flight is required");
        }

        if (log.getStatus() == null ||
                log.getStatus().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Status is required");
        }

        if (log.getChangedAt() == null) {
            throw new IllegalArgumentException(
                    "Changed date and time are required");
        }

        dao.saveStatusLog(log);
    }

    public FlightStatusLog getStatusLogById(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid Status Log ID");
        }

        return dao.getStatusLogById(id);
    }

    public List<FlightStatusLog> getAllStatusLogs() {
        return dao.getAllStatusLogs();
    }

    public void deleteStatusLog(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException(
                    "Invalid Status Log ID");
        }

        dao.deleteStatusLog(id);
    }
}

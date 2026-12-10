
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.CrewAssignmentDAO;
import com.ankur.FlightOperations.Entity.CrewAssignment;

import java.util.List;

public class CrewAssignmentService {

    private final CrewAssignmentDAO dao = new CrewAssignmentDAO();


    public void addAssignment(CrewAssignment assignment) {

        if (assignment == null) {
            throw new IllegalArgumentException(
                    "Assignment cannot be null");
        }

        if (assignment.getFlight() == null) {
            throw new IllegalArgumentException("Flight is required");
        }

        if (assignment.getEmployee() == null) {
            throw new IllegalArgumentException("Employee is required");
        }

        if (assignment.getRole() == null ||
                assignment.getRole().trim().isEmpty()) {
            throw new IllegalArgumentException("Role is required");
        }

        dao.saveAssignment(assignment);
    }

    public CrewAssignment getAssignmentById(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid Assignment ID");
        }

        return dao.getAssignmentById(id);
    }

    public List<CrewAssignment> getAllAssignments() {
        return dao.getAllAssignments();
    }

    public void updateAssignment(CrewAssignment assignment) {

        if (assignment == null ||
                assignment.getAssignmentId() == null) {
            throw new IllegalArgumentException(
                    "Invalid Assignment");
        }

        if (assignment.getRole() == null ||
                assignment.getRole().trim().isEmpty()) {
            throw new IllegalArgumentException("Role is required");
        }

        dao.updateAssignment(assignment);
    }


    public void deleteAssignment(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid Assignment ID");
        }

        dao.deleteAssignment(id);
    }
}

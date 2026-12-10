
package com.ankur.FlightOperations.Service;

import com.ankur.FlightOperations.DAO.AircraftDAO;
import com.ankur.FlightOperations.Entity.Aircraft;

import java.util.List;

public class AircraftService {

    private final AircraftDAO aircraftDAO = new AircraftDAO();

      public void addAircraft(Aircraft aircraft) {

        if (aircraft == null) {
            System.out.println("Aircraft cannot be null!");
            return;
        }

        if (aircraft.getRegistrationNo() == null ||
                aircraft.getRegistrationNo().isBlank()) {
            System.out.println("Registration number is required!");
            return;
        }

        if (aircraft.getCapacity() <= 0) {
            System.out.println("Aircraft capacity must be greater than zero!");
            return;
        }

        aircraftDAO.saveAircraft(aircraft);
    }
    public Aircraft getAircraftById(Long id) {
        return aircraftDAO.getAircraftById(id);
    }

    public List<Aircraft> getAllAircraft() {
        return aircraftDAO.getAllAircraft();
    }

    public void updateAircraft(Aircraft aircraft) {

        if (aircraft == null || aircraft.getAircraftId() == null) {
            System.out.println("Invalid aircraft details!");
            return;
        }

        aircraftDAO.updateAircraft(aircraft);
    }

    public void deleteAircraft(Long id) {

        if (id == null) {
            System.out.println("Aircraft ID is required!");
            return;
        }

        aircraftDAO.deleteAircraft(id);
    }
}

package com.ankur.FlightOperations.Service;
import com.ankur.FlightOperations.DAO.FlightDAO;
import com.ankur.FlightOperations.Entity.Flight;
import java.util.List;
public class FlightService {
    private final FlightDAO flightDAO = new FlightDAO();

    public void addFlight(Flight flight) {
        if (flight == null) {
            System.out.println("Flight cannot be null!");
            return;
        }
        if (flight.getFlightNo() == null ||
                flight.getFlightNo().isBlank()) {
            System.out.println("Flight number is required!");
            return;
        }
        if (flight.getDepartureTime() == null ||
                flight.getArrivalTime() == null ||
                !flight.getArrivalTime().isAfter(flight.getDepartureTime())) {
            System.out.println("Invalid flight timings!");
            return;
        }

        flightDAO.saveFlight(flight);
    }
    public Flight getFlightById(Long id) {
        return flightDAO.getFlightById(id);
    }

    public List<Flight> getAllFlights() {
        return flightDAO.getAllFlights();
    }


    public void updateFlight(Flight flight) {

        if (flight == null || flight.getFlightId() == null) {
            System.out.println("Invalid flight details!");
            return;
        }

        flightDAO.updateFlight(flight);
    }
    public void deleteFlight(Long id) {

        if (id == null) {
            System.out.println("Flight ID is required!");
            return;
        }

        flightDAO.deleteFlight(id);
    }
}

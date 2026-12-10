
package com.ankur.Service;

import com.ankur.DAO.FlightDao;
import com.ankur.DAO.SeatDao;
import com.ankur.DAO.TicketDao;
import com.ankur.Entity.Flight;
import com.ankur.Entity.Seat;
import com.ankur.Entity.Ticket;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;
public class FlightSearchService {
    private final FlightDao flightDao = new FlightDao();
    private final SeatDao seatDao = new SeatDao();
    private final TicketDao ticketDao = new TicketDao();
    public List<Flight> searchFlights(String sourceCode,String destinationCode) {
        return flightDao.searchFlights(sourceCode, destinationCode)
                .stream()
                .filter(flight ->
                        flight.getStatus() != null &&
                                flight.getStatus().name().equals("SCHEDULED"))
                .collect(Collectors.toList());
    }
    public List<Flight> searchFlights(String sourceCode,
                                      String destinationCode,
                                      LocalDate departureDate) {
        if (departureDate == null) {
            throw new IllegalArgumentException(
                    "Departure date is required!"
            );
        }
        return flightDao.searchFlights(sourceCode, destinationCode)
                .stream()
                .filter(flight ->
                        flight.getStatus() != null &&
                                flight.getStatus().name().equals("SCHEDULED"))
                .filter(flight ->
                        flight.getDepartureTime() != null &&
                                flight.getDepartureTime().toLocalDate()
                                        .equals(departureDate))
                .collect(Collectors.toList());
    }
    public List<Seat> getAvailableSeats(Long flightId) {
        Flight flight = flightDao.getFlightById(flightId);
        if (flight == null) {
            throw new RuntimeException("Flight not found!");
        }
        if (flight.getStatus() == null ||
                !flight.getStatus().name().equals("SCHEDULED")) {

            throw new RuntimeException(
                    "Seats are not available for this flight!"
            );
        }
        List<Seat> aircraftSeats =
                seatDao.getSeatsByAircraftId(
                        flight.getAircraft().getAircraftId()
                );
        List<Ticket> bookedTickets = ticketDao.getAllTickets();
        Set<Long> bookedSeatIds = new HashSet<>();
        for (Ticket ticket : bookedTickets) {
            if (ticket.getFlight().getFlightId().equals(flightId) &&
                    !"CANCELLED".equals(ticket.getStatus())) {
                bookedSeatIds.add(ticket.getSeat().getSeatId());
            }
        }
        return aircraftSeats.stream()
                .filter(seat ->
                        !bookedSeatIds.contains(seat.getSeatId()))
                .collect(Collectors.toList());
    }
    public void displayFlights(List<Flight> flights) {

        if (flights == null || flights.isEmpty()) {
            System.out.println("No flights found!");
            return;
        }
        System.out.println("\nAVAILABLE FLIGHTS");
        for (Flight flight : flights) {
            System.out.println("Flight ID: " + flight.getFlightId());
            System.out.println("Flight Number: " + flight.getFlightNumber());
            System.out.println("Source: " +flight.getSourceAirport().getAirportName());
            System.out.println("Destination: " +flight.getDestinationAirport().getAirportName());
            System.out.println("Departure: " + flight.getDepartureTime());
            System.out.println("Arrival: " + flight.getArrivalTime());
            System.out.println("Aircraft: " + flight.getAircraft().getModelName());
            System.out.println("Ticket Price: ₹" + flight.getTicketPrice());
            System.out.println("Status: " + flight.getStatus());
        }

    }
}

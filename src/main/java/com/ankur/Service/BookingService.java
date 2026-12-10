
package com.ankur.Service;

import com.ankur.DAO.BookingDao;
import com.ankur.DAO.UserDao;
import com.ankur.DAO.TicketDao;
import com.ankur.DAO.FlightDao;
import com.ankur.DAO.PassengerDao;
import com.ankur.DAO.SeatDao;

import com.ankur.Entity.Booking;
import com.ankur.Entity.User;
import com.ankur.Entity.Ticket;
import com.ankur.Entity.Flight;
import com.ankur.Entity.Passenger;
import com.ankur.Entity.Seat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class BookingService {

    private final BookingDao bookingDao = new BookingDao();
    private final UserDao userDao = new UserDao();
    private final TicketDao ticketDao = new TicketDao();
    private final FlightDao flightDao = new FlightDao();
    private final PassengerDao passengerDao = new PassengerDao();
    private final SeatDao seatDao = new SeatDao();


    public Booking createPendingBooking(Long userId, BigDecimal totalAmount) {
        User user = userDao.getUserById(userId);
        if (user == null) {
            throw new RuntimeException("User not found!");
        }
        Booking booking = new Booking();
        String pnr = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 10)
                .toUpperCase();
        booking.setPnr(pnr);
        booking.setBookedAt(LocalDateTime.now());
        booking.setTotalAmount(totalAmount);
        booking.setStatus("PENDING");
        booking.setUser(user);
        bookingDao.saveBooking(booking);
        System.out.println("Booking created successfully!");
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("PNR: " + booking.getPnr());

        return booking;
    }

     public Ticket addTicketToBooking(
            Long bookingId,
            Long passengerId,
            Long flightId,
            Long seatId) {
        Booking booking = bookingDao.getBookingById(bookingId);
        Passenger passenger = passengerDao.getPassengerById(passengerId);
        Flight flight = flightDao.getFlightById(flightId);
        Seat seat = seatDao.getSeatById(seatId);
        if (booking == null) {
            throw new RuntimeException("Booking not found!");
        }
        if (passenger == null) {
            throw new RuntimeException("Passenger not found!");
        }
        if (flight == null) {
            throw new RuntimeException("Flight not found!");
        }
        if (seat == null) {
            throw new RuntimeException("Seat not found!");
        }
        if (!seat.getAircraft().getAircraftId()
                .equals(flight.getAircraft().getAircraftId())) {

            throw new RuntimeException(
                    "This seat does not belong to the flight aircraft!"
            );
        }
        if (ticketDao.isSeatAlreadyBooked(flightId, seatId)) {
            throw new RuntimeException(
                    "This seat is already booked for this flight!"
            );
        }
        if (!"PENDING".equals(booking.getStatus())) {
            throw new RuntimeException(
                    "Tickets can only be added to pending bookings!"
            );
        }
        Ticket ticket = new Ticket();
        ticket.setBooking(booking);
        ticket.setPassenger(passenger);
        ticket.setFlight(flight);
        ticket.setSeat(seat);
        BigDecimal fare = BigDecimal.valueOf(flight.getTicketPrice());
        ticket.setFare(fare);
        ticket.setStatus("PENDING");
        ticketDao.saveTicket(ticket);
        List<Ticket> tickets =ticketDao.getTicketsByBookingId(bookingId);
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (Ticket t : tickets) {
            if (!"CANCELLED".equals(t.getStatus())) {
                totalAmount = totalAmount.add(t.getFare());
            }
        }
        booking.setTotalAmount(totalAmount);
        bookingDao.updateBooking(booking);
        System.out.println("Ticket added successfully!");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Updated Booking Amount: " + totalAmount);
        return ticket;
    }
}

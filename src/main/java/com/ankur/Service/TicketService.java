package com.ankur.Service;
import com.ankur.DAO.TicketDao;
import com.ankur.DAO.AddOnDao;
import com.ankur.DAO.BookingDao;
import com.ankur.Entity.Ticket;
import com.ankur.Entity.AddOn;
import com.ankur.Entity.Booking;
import java.math.BigDecimal;
import java.util.List;
public class TicketService {
    private final TicketDao ticketDao = new TicketDao();
    private final AddOnDao addOnDao = new AddOnDao();
    private final BookingDao bookingDao = new BookingDao();
    public void addAddOnToTicket(Long ticketId, Long addOnId) {
        Ticket ticket = ticketDao.getTicketById(ticketId);
        AddOn addOn = addOnDao.getAddOnById(addOnId);
        if (ticket == null) {
            throw new RuntimeException("Ticket not found!");
        }
        if (addOn == null) {
            throw new RuntimeException("Add-on not found!");
        }
        if ("CANCELLED".equals(ticket.getStatus())) {
            throw new RuntimeException(
                    "Cannot add add-ons to a cancelled ticket!"
            );
        }
        if (!"PENDING".equals(ticket.getBooking().getStatus())) {
            throw new RuntimeException(
                    "Add-ons can only be selected for pending bookings!"
            );
        }
         boolean alreadySelected = ticket.getAddOns()
                .stream()
                .anyMatch(existingAddOn ->
                        existingAddOn.getAddOnId().equals(addOnId));
        if (alreadySelected) {
            throw new RuntimeException(
                    "This add-on is already selected for this ticket!"
            );
        }
        ticket.getAddOns().add(addOn);
         ticketDao.updateTicket(ticket);
         updateBookingTotal(ticket.getBooking().getBookingId());
        System.out.println("Add-on added successfully!");
        System.out.println("Add-on: " + addOn.getName());
        System.out.println("Price: " + addOn.getPrice());
    }
    private void updateBookingTotal(Long bookingId) {
        List<Ticket> tickets =ticketDao.getTicketsByBookingId(bookingId);
        BigDecimal total = BigDecimal.ZERO;
        for (Ticket ticket : tickets) {
            if (!"CANCELLED".equals(ticket.getStatus())) {
                total = total.add(ticket.getFare());

                for (AddOn addOn : ticket.getAddOns()) {
                    total = total.add(addOn.getPrice());
                }
            }
        }
        Booking booking = bookingDao.getBookingById(bookingId);
        if (booking == null) {
            throw new RuntimeException("Booking not found!");
        }
        booking.setTotalAmount(total);
        bookingDao.updateBooking(booking);
        System.out.println("Updated Booking Total: " + total);
    }
}

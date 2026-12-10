package model;
import contracts.Bookable;
// Creates a VIPTicket class that inherits from Ticket
public class VIPTicket extends Ticket implements Bookable {

    // Constructor that receives the seat number and booking status
    public VIPTicket(int seatNumber, String bookingStatus) {

        // Calls the constructor of the parent class
        super(seatNumber, bookingStatus);
    }

    // Overrides the calculatePrice() method from Ticket
    @Override
    public double getPrice() {

        // Returns the fixed price of a VIP ticket
        return 1000.00;
    }

    // Overrides the getTicketType() method from Ticket
    @Override
    public String getTicketType() {

        // Returns the ticket type
        return "VIP";
    }
     // Books the ticket
    @Override
    public void book() {
        if (getBookingStatus().equalsIgnoreCase("Open")) {
            setBookingStatus("Booked");
            System.out.println("Ticket successfully booked!");
        } else {
            System.out.println("Sorry! This seat is already booked.");
        }
    }

    // Cancels the booking
    @Override
    public void cancel() {
        if (getBookingStatus().equalsIgnoreCase("Booked")) {
            setBookingStatus("Open");
            System.out.println("Booking successfully cancelled!");
        } else {
            System.out.println("This seat is not currently booked.");
        }
    }
}


package model;
import contracts.Bookable;
// Creates a RegularTicket class that inherits from Ticket
public class RegularTicket extends Ticket implements Bookable {

    // Constructor that receives the seat number and booking status
    public RegularTicket(int seatNumber, String bookingStatus) {

        // Calls the constructor of the parent class (Ticket)
        // Passes the seat number and booking status to Ticket
        super(seatNumber, bookingStatus);
    }

    // Overrides the abstract calculatePrice() method from Ticket
    @Override
    public double getPrice() {

        // Returns the fixed price of a regular ticket
        return 500.00;
    }

    // Overrides the abstract getTicketType() method from Ticket
    @Override
    public String getTicketType() {

        // Returns the type of this ticket
        return "Regular";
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


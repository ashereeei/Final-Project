
// Creates a VIPTicket class that inherits from Ticket
public class VIPTicket extends Ticket {

    // Constructor that receives the seat number and booking status
    public VIPTicket(int seatNumber, String bookingStatus) {

        // Calls the constructor of the parent class
        super(seatNumber, bookingStatus);
    }

    // Overrides the calculatePrice() method from Ticket
    @Override
    public double calculatePrice() {

        // Returns the fixed price of a VIP ticket
        return 1000.00;
    }

    // Overrides the getTicketType() method from Ticket
    @Override
    public String getTicketType() {

        // Returns the ticket type
        return "VIP";
    }
}

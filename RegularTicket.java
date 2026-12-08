// Creates a RegularTicket class that inherits from Ticket
public class RegularTicket extends Ticket {

    // Constructor that receives the seat number and booking status
    public RegularTicket(int seatNumber, String bookingStatus) {

        // Calls the constructor of the parent class (Ticket)
        // Passes the seat number and booking status to Ticket
        super(seatNumber, bookingStatus);
    }

    // Overrides the abstract calculatePrice() method from Ticket
    @Override
    public double calculatePrice() {

        // Returns the fixed price of a regular ticket
        return 500.00;
    }

    // Overrides the abstract getTicketType() method from Ticket
    @Override
    public String getTicketType() {

        // Returns the type of this ticket
        return "Regular";
    }
}

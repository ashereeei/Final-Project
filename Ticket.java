public abstract class Ticket {
    private int seatNumber;
    private String bookingStatus;

    //Constructors
   public Ticket(int seatNumber, String bookingStatus) {
        if (seatNumber > 0) {
            this.seatNumber = seatNumber;
        } else {
            this.seatNumber = 0;
        }
        if (bookingStatus != null && 
            (bookingStatus.equalsIgnoreCase("Open") || 
            bookingStatus.equalsIgnoreCase("Booked"))) {
        this.bookingStatus = bookingStatus;
        } else {
        this.bookingStatus = "Open";
        }
    }
    //Setters & Getters
    public void setSeatNumber(int number) {
     if (number > 0) {
            this.seatNumber= number;
        } else {
            System.out.println("Invalid Seat Number.Number must be greater than 0.");
        }
    }
    public int getSeatNumber() {
        return seatNumber;
    }
    public void setBookingStatus(String bookingStatus) {
     if (bookingStatus != null &&
        (bookingStatus.equalsIgnoreCase("Open") ||
        bookingStatus.equalsIgnoreCase("Booked"))) {
        this.bookingStatus = bookingStatus;
       } else {
        System.out.println("Invalid booking status.");
       }
    }
    public String getBookingStatus() {
        return bookingStatus;
    }
   public void displayTicketInfo() {
    System.out.println("Seat Number: " + seatNumber);
    System.out.println("Booking Status: " + bookingStatus);
    System.out.println("Ticket Type: " + getTicketType());
    System.out.println("Price: " + calculatePrice());
}
   public abstract double calculatePrice();
   public abstract String getTicketType();
}

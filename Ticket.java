public abstract class Ticket {
    private int ticketID;
    private String customerName;
    private double price;
    private String bookingStatus;

    //Constructors
    Ticket(int ticketID, String customerName, double price, String bookingStatus) {
        if (ticketID > 0) {
            this.ticketID = ticketID;
        } else {
            this.ticketID = 0;
        }
        if (customerName != null && !customerName.trim().isEmpty()) {
            this.customerName = customerName;
        } else {
            this.customerName = "Unknown";
        }
        if (price > 0) {
            this.price = price;
        } else {
            this.price = 0;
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
    public void setTicketID(int id) {
     if (id > 0) {
            this.ticketID = id;
        } else {
            System.out.println("Invalid Ticket ID. ID must be greater than 0.");
        }
    }
    public int getTicketID() {
        return ticketID;
    }
    public void setCustomerName(String name) {
     if (name != null && !name.trim().isEmpty()) {
            this.customerName = name;
        } else {
            System.out.println("Invalid Name");
    }
}
    public String getCustomerName() {
        return customerName;
    }

    public void setPrice(double price) {
      if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price. Price must be greater than 0.");
        }
    }
    public double getPrice() {
        return price;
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
    System.out.println("Ticket ID: " + ticketID +
                       "Customer Name: " + customerName +
                       "Price: " + price +
                       "Booking Status: " + bookingStatus +
                       "Ticket Type: " + getTicketType());
   }
   public abstract double calculatePrice();
   public abstract String getTicketType();
}

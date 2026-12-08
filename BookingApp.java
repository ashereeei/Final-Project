public class BookingApp {
  public static void main(String[] args) {

    //Created ticket arrays
   Ticket[] musicFestivalTickets = createTickets();
   //displayInfo
   displayTickets(musicFestivalTickets);
  }  
  //tickets
  public static Ticket[] createTickets() {
    Ticket[] tickets = new Ticket[10];

    for (int i = 0; i < tickets.length; i++) {
        tickets[i] = new RegularTicket(i + 1, "Open");
    }

    return tickets;
}
//Display Method
public static void displayTickets(Ticket[] tickets) {
    for (Ticket ticket : tickets) {
        System.out.println("Seat: " + ticket.getSeatNumber()
            + " | Status: " + ticket.getBookingStatus());
    }
}
}

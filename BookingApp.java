import java.util.Scanner;

public class BookingApp {
  public static void main(String[] args) {
  
     Scanner input = new Scanner(System.in);
    //Created ticket arrays
   Ticket[] musicFestivalTickets = createTickets();
   //displayInfo
   displayTickets(musicFestivalTickets);

   int choice;

   do {
            System.out.println("\n==============================");
            System.out.println("       EVENT TICKET BOOKING");
            System.out.println("================================");
            System.out.println("1. View Seats");
            System.out.println("2. Book Seats");
            System.out.println("3. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

    choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("View Seats");
                    break;

                case 2:
                    System.out.println("Book a Ticket");
                    break;

                case 3:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        input.close();
    }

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


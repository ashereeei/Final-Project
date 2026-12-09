import java.util.Scanner;

public class BookingApp {
  public static void main(String[] args) {
  
     Scanner input = new Scanner(System.in);
    //Created ticket arrays
   Ticket[] musicFestivalTickets = createTickets();
 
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
        int viewChoice;

        do {
            System.out.println("\n===== VIEW SEATS =====");
            System.out.println("Select time slot");
            System.out.println("1. 9:00 AM");
            System.out.println("2. 1:00 PM");
            System.out.println("3. 5:00 PM");
            System.out.println("4. Back to Main Menu");

            System.out.print("Select time slot: ");
            viewChoice = input.nextInt();

            if (viewChoice < 1 || viewChoice > 4) {
                System.out.println("Invalid entry! Please try again.");
            }

        } while (viewChoice < 1 || viewChoice > 4);

        if (viewChoice != 4) {
            System.out.println("\nAvailable Seats:");
            displayTickets(musicFestivalTickets);
        }

        break;

    case 2:
    int seatNumber;
    int bookingChoice;

    do {
        System.out.println("\n===== BOOK A TICKET =====");

        // Display available seats
        displayTickets(musicFestivalTickets);

        System.out.print("\nSelect a seat (1-10): ");
        seatNumber = input.nextInt();

        if (seatNumber < 1 || seatNumber > 10) {
            System.out.println("Invalid seat number!");
            bookingChoice = 2;
            continue;
        }

        System.out.println("\nSelected Seat: " + seatNumber);
        System.out.println("1. Confirm Booking");
        System.out.println("2. Choose Another Seat");
        System.out.print("Enter choice: ");
        bookingChoice = input.nextInt();

        if (bookingChoice == 1) {
            Bookable ticket =
                (Bookable) musicFestivalTickets[seatNumber - 1];

            ticket.book();
        } else if (bookingChoice != 2) {
            System.out.println("Invalid choice!");
            bookingChoice = 2;
        }

    } while (bookingChoice == 2);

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
    

  //tickets
  public static Ticket[] createTickets() {

        Ticket[] tickets = new Ticket[10];

        for (int i = 0; i < tickets.length; i++) {

            if (i < 5) {
                tickets[i] = new RegularTicket(i + 1, "Open");
            } else {
                tickets[i] = new VIPTicket(i + 1, "Open");
            }
        }

        return tickets;
    }
public static void displayTickets(Ticket[] tickets) {

    System.out.println("\n==============================================");
    System.out.printf("%-12s %-15s %-12s %-10s%n",
            "Seat Number", "Status", "Ticket Type", "Price");
    System.out.println("==============================================");

    for (Ticket ticket : tickets) {
        System.out.printf("%-12d %-15s %-12s %-10.2f%n",
                ticket.getSeatNumber(),
                ticket.getBookingStatus(),
                ticket.getTicketType(),
                ticket.getPrice());
    }

    System.out.println("==============================================");
}
} 


import java.util.Scanner;

public class BookingApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create separate ticket arrays for each time slot
        Ticket[][] timeSlotTickets = new Ticket[3][];

        timeSlotTickets[0] = createTickets(); // 9:00 AM
        timeSlotTickets[1] = createTickets(); // 1:00 PM
        timeSlotTickets[2] = createTickets(); // 5:00 PM

        int choice;
        String selectedTimeSlot = "";

        do {
            System.out.println("\n==============================");
            System.out.println("       EVENT TICKET BOOKING");
            System.out.println("==============================");
            System.out.println("1. View Seats");
            System.out.println("2. Book Seats");
            System.out.println("3. Exit");
            System.out.println("==============================");
            System.out.print("Enter your choice: ");

           choice = getValidInteger(input);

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
                        viewChoice = getValidInteger(input);

                        if (viewChoice < 1 || viewChoice > 4) {
                            System.out.println("Invalid entry! Please try again.");
                        }

                    } while (viewChoice < 1 || viewChoice > 4);

                    if (viewChoice >= 1 && viewChoice <= 3) {

                        // Get tickets for the selected time slot
                        Ticket[] musicFestivalTickets =
                                timeSlotTickets[viewChoice - 1];

                        System.out.println("\nAvailable Seats:");
                        displayTickets(musicFestivalTickets);
                    }

                    break;

                case 2:

                    int timeChoice;

                    // Select time slot
                    do {
                        System.out.println("\n===== SELECT TIME SLOT =====");
                        System.out.println("1. 9:00 AM");
                        System.out.println("2. 1:00 PM");
                        System.out.println("3. 5:00 PM");
                        System.out.print("Select time slot: ");

                        timeChoice = getValidInteger(input);

                        if (timeChoice < 1 || timeChoice > 3) {
                            System.out.println("Invalid time slot! Try again.");
                        }

                    } while (timeChoice < 1 || timeChoice > 3);

                    if (timeChoice == 1) {
                        selectedTimeSlot = "9:00 AM";
                    } else if (timeChoice == 2) {
                        selectedTimeSlot = "1:00 PM";
                    } else {
                        selectedTimeSlot = "5:00 PM";
                    }

                    // Get tickets for the selected time slot
                    Ticket[] musicFestivalTickets =
                            timeSlotTickets[timeChoice - 1];

                    int seatNumber;
                    int bookingChoice;

                    do {
                        System.out.println("\n===== BOOK A TICKET =====");

                        // Display available seats
                        displayTickets(musicFestivalTickets);

                        System.out.print("\nSelect a seat (1-10): ");
                        seatNumber = getValidInteger(input);

                        if (seatNumber < 1 || seatNumber > 10) {
                            System.out.println("Invalid seat number!");
                            bookingChoice = 2;
                            continue;
                        }

                        // Get selected ticket
                        Ticket selectedTicket =
                                musicFestivalTickets[seatNumber - 1];

                        System.out.println("\n===== SELECTED TICKET =====");
                        selectedTicket.displayTicketInfo();

                        System.out.println("\n1. Confirm Booking");
                        System.out.println("2. Choose Another Seat");
                        System.out.print("Enter choice: ");
                        bookingChoice = getValidInteger(input);

                        if (bookingChoice == 1) {

                            if (selectedTicket.getBookingStatus()
                                    .equalsIgnoreCase("Open")) {

                                Bookable ticket = (Bookable) selectedTicket;
                                ticket.book();

                                displayBookingSummary(
                                        selectedTicket,
                                        selectedTimeSlot
                                );

                            } else {
                                System.out.println("This seat is already booked!");
                                bookingChoice = 2;
                            }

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

    // Creates Regular and VIP tickets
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

    // Displays ticket information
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

    // Displays booking summary
    public static void displayBookingSummary(Ticket ticket, String timeSlot) {

        System.out.println("\n================================");
        System.out.println("        BOOKING SUMMARY");
        System.out.println("================================");

        System.out.println("Event: Music Festival");
        System.out.println("Time Slot: " + timeSlot);
        System.out.println("Seat Number: " + ticket.getSeatNumber());
        System.out.println("Ticket Type: " + ticket.getTicketType());
        System.out.println("Booking Status: " + ticket.getBookingStatus());

        System.out.println("--------------------------------");
        System.out.printf("Total Amount: %.2f%n", ticket.getPrice());
        System.out.println("================================");
        System.out.println("Thank you for booking with us!");
    }
    public static int getValidInteger(Scanner input) {

        while (!input.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            input.next();
            System.out.print("Try again: ");
        }

        return input.nextInt();
}
}
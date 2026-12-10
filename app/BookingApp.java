package app;

import model.*;
import contracts.Bookable;
import java.util.Scanner;

public class BookingApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create separate ticket arrays for each time slot
        Ticket[][] timeSlotTickets = new Ticket[3][];

        timeSlotTickets[0] = createTickets(); // 9:00 AM
        timeSlotTickets[1] = createTickets(); // 1:00 PM
        timeSlotTickets[2] = createTickets(); // 5:00 PM

        System.out.println("\n==============================");
        System.out.println("      EVENT TICKET BOOKING");
        System.out.println("==============================");
        System.out.println("========Music Festival========");

        System.out.print("\nEnter your name: ");
        String customerName = input.nextLine();

        int choice;
        String selectedTimeSlot = "";
        String eventDate = "December 20, 2026";

        do {
            System.out.println("\n1. View Seats");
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

       // Store the selected tickets
        Ticket[] selectedTickets = new Ticket[10];
            int selectedCount = 0;

        do {
            System.out.println("\n===== BOOK A TICKET =====");

        // Display available seats
        displayTickets(musicFestivalTickets);

        System.out.print("\nSelect a seat (1-10) or enter 0 to finish: ");
        seatNumber = getValidInteger(input);

       // Stop selecting seats
        if (seatNumber == 0) {

        break;
    }

        // Validate seat number
        if (seatNumber < 1 || seatNumber > 10) {
            System.out.println("Invalid seat number!");
            continue;
    }

        // Get selected ticket
        Ticket selectedTicket = musicFestivalTickets[seatNumber - 1];

    // Check if seat is already booked
        if (selectedTicket.getBookingStatus().equalsIgnoreCase("Booked")) {
        System.out.println("Sorry! This seat is already booked.");
        continue;
    }

        // Check if seat was already selected
        boolean alreadySelected = false;

        for (int i = 0; i < selectedCount; i++) {
            if (selectedTickets[i].getSeatNumber() == seatNumber) {
            alreadySelected = true;
            break;
        }
    }

        if (alreadySelected) {
            System.out.println("You have already selected this seat!");
        continue;
    }

    // Add ticket to selected tickets
    selectedTickets[selectedCount] = selectedTicket;
    selectedCount++;

    System.out.println("Seat " + seatNumber + " added successfully!");

} while (seatNumber != 0);

// Check if user selected any seats
if (selectedCount > 0) {

    System.out.println("\n===== SELECTED SEATS =====");

    for (int i = 0; i < selectedCount; i++) {
        selectedTickets[i].displayTicketInfo();
        System.out.println("------------------------");
    }

    System.out.println("1. Confirm Booking");
    System.out.println("2. Cancel Booking");
    System.out.print("Enter choice: ");

    bookingChoice = getValidInteger(input);

    if (bookingChoice == 1) {

        // Book all selected tickets
        for (int i = 0; i < selectedCount; i++) {
            Bookable ticket = (Bookable) selectedTickets[i];
            ticket.book();
        }

        displayBookingSummary(
                selectedTickets,
                selectedCount,
                selectedTimeSlot,
                eventDate,
                customerName
        );

    } else {
        System.out.println("Booking cancelled!");
    }

} else {
    System.out.println("No seats selected.");
}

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

   // Displays multiple booking summary
public static void displayBookingSummary(
        Ticket[] tickets, int count, String timeSlot, String eventDate, String customerName) {

    double totalAmount = 0;

    System.out.println("\n================================");
    System.out.println("        BOOKING SUMMARY");
    System.out.println("================================");

    System.out.println("Customer Name: " + customerName);
    System.out.println("Event: Music Festival");
    System.out.println("Event Date: " + eventDate);
    System.out.println("Time Slot: " + timeSlot);

    System.out.println("\nSelected Tickets:");

    for (int i = 0; i < count; i++) {

        System.out.println("------------------------");
        System.out.println("Seat Number: " + tickets[i].getSeatNumber());
        System.out.println("Ticket Type: " + tickets[i].getTicketType());
        System.out.println("Booking Status: " + tickets[i].getBookingStatus());
        System.out.printf("Price: %.2f%n", tickets[i].getPrice());

        totalAmount += tickets[i].getPrice();
    }

    System.out.println("--------------------------------");
    System.out.println("Total Tickets: " + count);
    System.out.printf("Total Amount: %.2f%n", totalAmount);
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
package jav1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Sample Movies & Screens
        Movie m1 = new Movie("Inception", "Sci-Fi", 148);
        Movie m2 = new Movie("Avengers", "Action", 180);

        Screen s1 = new Screen(1, 10);
        Screen s2 = new Screen(2, 15);

        Show show1 = new Show(m1, s1, "10:00 AM");
        Show show2 = new Show(m2, s2, "2:00 PM");

        List<Show> shows = new ArrayList<>();
        shows.add(show1);
        shows.add(show2);

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Cinema Booking System!");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your email: ");
        String email = sc.nextLine();
        Customer customer = new Customer(name, email);

        System.out.println("Available Shows:");
        int count = 1;
        for (Show show : shows) {
            System.out.println(count + ". " + show);
            count++;
        }

        System.out.print("Select show number: ");
        int showChoice = sc.nextInt();
        Show selectedShow = shows.get(showChoice - 1);

        System.out.println("Available Seats:");
        selectedShow.displayAvailableSeats();

        System.out.print("Enter number of seats to book: ");
        int seatsToBook = sc.nextInt();
        List<Seat> seatsBooking = new ArrayList<>();
        for (int i = 0; i < seatsToBook; i++) {
            System.out.print("Enter seat number: ");
            int seatNum = sc.nextInt();
            Seat seat = selectedShow.getScreen().getSeat(seatNum);
            if (seat != null && !seat.isBooked()) {
                seatsBooking.add(seat);
            } else {
                System.out.println("Seat unavailable, choose another.");
                i--;
            }
        }

        Booking booking = new Booking(customer, selectedShow, seatsBooking);
        System.out.println("Booking Successful!");
        System.out.println(booking);

        // Optional: Concession Order
        ConcessionOrder order = new ConcessionOrder(customer);
        sc.nextLine(); // consume newline
        System.out.print("Do you want concessions? (yes/no): ");
        String response = sc.nextLine();
        if (response.equalsIgnoreCase("yes")) {
            boolean ordering = true;
            while (ordering) {
                System.out.print("Enter item name: ");
                String item = sc.nextLine();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                order.addItem(item, qty);
                sc.nextLine(); // consume newline
                System.out.print("Add more? (yes/no): ");
                String more = sc.nextLine();
                if (!more.equalsIgnoreCase("yes")) ordering = false;
            }
            order.displayOrder();
        }

        sc.close();
    }
}


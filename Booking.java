package jav1;

import java.util.List;

public class Booking {
    private Customer customer;
    private Show show;
    private List<Seat> bookedSeats;

    public Booking(Customer customer, Show show, List<Seat> bookedSeats) {
        this.customer = customer;
        this.show = show;
        this.bookedSeats = bookedSeats;
        for (Seat seat : bookedSeats) {
            seat.book(); // Prevent double booking
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public Show getShow() {
        return show;
    }

    public List<Seat> getBookedSeats() {
        return bookedSeats;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Booking for ").append(customer).append("\n");
        sb.append("Show: ").append(show).append("\nSeats: ");
        for (Seat seat : bookedSeats) {
            sb.append(seat.getSeatNumber()).append(" ");
        }
        return sb.toString();
    }
}


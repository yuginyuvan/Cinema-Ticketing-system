package jav1;
import java.util.List;
public class Show {

	    private Movie movie;
	    private Screen screen;
	    private String showTime;

	    public Show(Movie movie, Screen screen, String showTime) {
	        this.movie = movie;
	        this.screen = screen;
	        this.showTime = showTime;
	    }

	    public Movie getMovie() {
	        return movie;
	    }

	    public Screen getScreen() {
	        return screen;
	    }

	    public String getShowTime() {
	        return showTime;
	    }

	    public void displayAvailableSeats() {
	        List<Seat> seats = screen.getSeats();
	        for (Seat seat : seats) {
	            if (!seat.isBooked()) {
	                System.out.print(seat.getSeatNumber() + " ");
	            }
	        }
	        System.out.println();
	    }

	    @Override
	    public String toString() {
	        return movie + " at " + showTime + " on Screen " + screen.getScreenNumber();
	    }
	}


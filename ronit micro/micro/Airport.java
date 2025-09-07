import java.util.ArrayList;

public class Airport {
    private ArrayList<Flight> flights = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    public void addFlight(Flight flight) {
        flights.add(flight);
        System.out.println("Flight added successfully.");
    }

    public void listAllFlights() {
        if (flights.isEmpty()) {
            System.out.println("No flights available.");
        } else {
            System.out.println("Available Flights:");
            System.out.println("+--------------+-----------------+--------------+--------------+---------------------+---------------------+--------+");
            System.out.println("| Flight Number| Airline         | Departure    | Arrival      | Departure Time      | Arrival Time        | Price  |");
            System.out.println("+--------------+-----------------+--------------+--------------+---------------------+---------------------+--------+");
            for (Flight flight : flights) {
                System.out.println(flight.getDetails());
            }
            System.out.println("+--------------+-----------------+--------------+--------------+---------------------+---------------------+--------+");
        }
    }

    public void bookFlight(Booking booking) {
        bookings.add(booking);
        System.out.println("Flight booked successfully.");
    }

    public ArrayList<Flight> getFlights() {
        return flights;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }
}

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

class Flight {
    // existing Flight class code
}

class Passenger {
    // existing Passenger class code
}

class Payment {
    // existing Payment class code
}

class Booking {
    // existing Booking class code
}

class Airport {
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

    public static Airport loadFromFile() {
        // Implement loading from file if necessary
        return new Airport();
    }

    public void saveToFile() {
        // Implement saving to file if necessary
    }
}

public class Main {
    private static final String ADMIN_USERNAME = "Dharam";
    private static final String ADMIN_PASSWORD = "123";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Airport airport = Airport.loadFromFile();

        while (true) {
            clearScreen();
            System.out.println("Login as:");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int userType = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (userType) {
                case 1:
                    adminLogin(scanner, airport);
                    break;
                case 2:
                    userMenu(scanner, airport);
                    break;
                case 3:
                    airport.saveToFile();
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private static void adminLogin(Scanner scanner, Airport airport) {
        int attempts = 0;
        while (attempts < 3) {
            clearScreen();
            System.out.println("Enter admin Information ");
            System.out.print("Enter admin username: ");
            String username = scanner.nextLine();
            System.out.print("Enter admin password: ");
            String password = scanner.nextLine();

            if (username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)) {
                adminMenu(scanner, airport);
                return;
            } else {
                attempts++;
                System.out.println("Invalid credentials. Attempts left: " + (3 - attempts));
            }
        }
        System.out.println("Too many failed attempts. Returning to main menu...");
        scanner.nextLine(); // Consume newline
    }

    private static void adminMenu(Scanner scanner, Airport airport) {
        while (true) {
            clearScreen();
            System.out.println("Airport Management System - Admin");
            System.out.println("1. Add Flight");
            System.out.println("2. List All Flights");
            System.out.println("3. List All Bookings");
            System.out.println("4. Exit to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addFlight(scanner, airport);
                    break;
                case 2:
                    airport.listAllFlights();
                    break;
                case 3:
                    listAllBookings(airport);
                    break;
                case 4:
                    System.out.println("Returning to main menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.print("Press Enter to continue...");
            scanner.nextLine(); // Wait for Enter key
        }
    }

    private static void addFlight(Scanner scanner, Airport airport) {
        System.out.print("Enter flight number: ");
        String flightNumber = scanner.nextLine();

        System.out.print("Enter airline: ");
        String airline = scanner.nextLine();

        System.out.print("Enter departure city: ");
        String departureCity = scanner.nextLine();

        System.out.print("Enter arrival city: ");
        String arrivalCity = scanner.nextLine();

        System.out.print("Enter departure time (dd-MM-yyyy HH:mm): ");
        String departureTimeString = scanner.nextLine();
        Date departureTime = parseDate(departureTimeString);
        if (departureTime == null) {
            System.out.println("Invalid date format. Please enter in the format: dd-MM-yyyy HH:mm");
            return;
        }

        System.out.print("Enter arrival time (dd-MM-yyyy HH:mm): ");
        String arrivalTimeString = scanner.nextLine();
        Date arrivalTime = parseDate(arrivalTimeString);
        if (arrivalTime == null) {
            System.out.println("Invalid date format. Please enter in the format: dd-MM-yyyy HH:mm");
            return;
        }

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        Flight flight = new Flight(flightNumber, airline, departureCity, arrivalCity, departureTime, arrivalTime, price);
        airport.addFlight(flight);
        System.out.print("Press Enter to continue...");
        scanner.nextLine(); // Wait for Enter key
    }

    private static Date parseDate(String dateString) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        try {
            return dateFormat.parse(dateString);
        } catch (ParseException e) {
            return null;
        }
    }

    private static void listAllBookings(Airport airport) {
        clearScreen();
        ArrayList<Booking> bookings = airport.getBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
        } else {
            System.out.println("All Bookings:");
            System.out.println("+--------------+------------------------+----------+--------+----------------------+");
            System.out.println("| Flight Number| Passenger              | Gender   | Amount | Payment Method       |");
            System.out.println("+--------------+------------------------+----------+--------+----------------------+");
            for (Booking booking : bookings) {
                System.out.println(booking.getDetails());
            }
            System.out.println("+--------------+------------------------+----------+--------+----------------------+");
        }
        System.out.print("Press Enter to continue...");
        new Scanner(System.in).nextLine(); // Wait for Enter key
    }

    private static void userMenu(Scanner scanner, Airport airport) {
        while (true) {
            clearScreen();
            System.out.println("Airport Management System - User");
            System.out.println("1. List All Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. Exit to Main Menu");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    airport.listAllFlights();
                    break;
                case 2:
                    bookFlight(scanner, airport);
                    break;
                case 3:
                    System.out.println("Returning to main menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.print("Press Enter to continue...");
            scanner.nextLine(); // Wait for Enter key
        }
    }

    private static void bookFlight(Scanner scanner, Airport airport) {
        clearScreen();
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter your last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter your gender: ");
        String gender = scanner.nextLine();

        System.out.print("Enter your mobile number: ");
        String mobileNumber = scanner.nextLine();

        // Display available flights
        airport.listAllFlights();

        System.out.print("Enter flight number to book: ");
        String flightNumber = scanner.nextLine();

        // Check if flight exists
        Flight selectedFlight = null;
        ArrayList<Flight> flights = airport.getFlights();
        for (Flight flight : flights) {
            if (flight.getFlightNumber().equals(flightNumber)) {
                selectedFlight = flight;
                break;
            }
        }

        if (selectedFlight == null) {
            System.out.println("Flight not found.");
            return;
        }

        System.out.println("Payment Methods:");
        System.out.println("1. Credit Card");
        System.out.println("2. PayPal");
        System.out.println("3. Bank Transfer");
        System.out.print("Choose a payment method: ");
        int paymentOption = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String paymentMethod;
        switch (paymentOption) {
            case 1:
                paymentMethod = "Credit Card";
                break;
            case 2:
                paymentMethod = "PayPal";
                break;
            case 3:
                paymentMethod = "Bank Transfer";
                break;
            default:
                System.out.println("Invalid payment option. Booking canceled.");
                return;
        }

        Payment payment = new Payment(paymentMethod, selectedFlight.getPrice());
        Passenger passenger = new Passenger(firstName, lastName, age, gender, mobileNumber);
        Booking booking = new Booking(selectedFlight, passenger, payment);

        airport.bookFlight(booking);
        System.out.print("Press Enter to continue...");
        scanner.nextLine(); // Wait for Enter key
    }
}

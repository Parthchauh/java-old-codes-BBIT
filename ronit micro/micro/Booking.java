import java.io.Serializable;

public class Booking implements Serializable {
     private Flight flight;
    private Passenger passenger;
    private Payment payment;

    public Booking(Flight flight, Passenger passenger, Payment payment) {
        this.flight = flight;
        this.passenger = passenger;
        this.payment = payment;
    }

    public String getDetails() {
        return String.format("| %-13s | %-22s | %-8s | %-6.2f | %-20s |", 
                flight.getFlightNumber(), 
                passenger.getFirstName() + " " + passenger.getLastName(), 
                passenger.getGender(), 
                payment.getAmount(), 
                payment.getMethod());
    }
    
    public void displayBookingDetails() {
        System.out.println("Flight Details:");
        System.out.println(flight.getDetails());
        System.out.println("Passenger Details:");
        System.out.println("Name: " + passenger.getFirstName() + " " + passenger.getLastName());
        System.out.println("Age: " + passenger.getAge());
        System.out.println("Gender: " + passenger.getGender());
        System.out.println("Mobile Number: " + passenger.getMobileNumber());
        System.out.println("Payment Details:");
        System.out.println("Method: " + payment.getMethod());
        System.out.println("Amount: " + payment.getAmount());
    }
}

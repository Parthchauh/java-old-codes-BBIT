import java.text.SimpleDateFormat;
import java.util.Date;

public class Flight {
    private String flightNumber;
    private String airline;
    private String departureCity;
    private String arrivalCity;
    private Date departureTime;
    private Date arrivalTime;
    private double price;

    public Flight(String flightNumber, String airline, String departureCity, String arrivalCity,
                  Date departureTime, Date arrivalTime, double price) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    public String getFlightNumber() {
        return flightNumber;
    }
public String getDetails() {
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
    return String.format("| %-12s | %-15s | %-12s | %-12s | %-18s | %-18s | %.2f |",
            flightNumber, airline, departureCity, arrivalCity, dateFormat.format(departureTime),
            dateFormat.format(arrivalTime), price);
}


    public double getPrice() {
        return price;
    }
}

import java.util.Scanner;
import java.awt.geom.*;
public class Elevator {
    static int currentFloor = 0;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String args[]) {
        int choice;

        while (true) {
            displayCurrentFloor();
            System.out.println("1. Call elevator");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    callElevator();
                    break;
                case 2:
                    System.out.println("Exiting elevator simulation. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    public static void callElevator() {
        System.out.println("The elevator is now on floor " + currentFloor);
        System.out.print("Which floor are you at now (0-10) where 0 = basement: ");
        int destinationFloor = scanner.nextInt();

        if (destinationFloor == currentFloor) {
            System.out.println("Enter the elevator");
            return;
        }

        System.out.println("Elevator is moving...");
        if (destinationFloor > currentFloor) {
            for (int floor = currentFloor + 1; floor <= destinationFloor; floor++) {
                System.out.println("Passing floor " + floor);
                currentFloor = floor;
            }
        } else {
            for (int floor = currentFloor - 1; floor >= destinationFloor; floor--) {
                System.out.println("Passing floor " + floor);
                currentFloor = floor;
            }
        }

        System.out.println("The elevator has arrived at floor " + currentFloor);
    }

    public static void displayCurrentFloor() {
        System.out.println("Current floor: " + currentFloor);
    }
}

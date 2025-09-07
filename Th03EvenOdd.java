class Th03Odd extends Thread {
    private int limit;

    public Th03Odd(int limit) {
        this.limit = limit; // Using 'this' to refer to the instance variable
    }

    public Th03Odd printOddNumbers() {
        System.out.println("Odd Thread Start");
        for (int i = 1; i < this.limit; i = i + 2) { // Using 'this' to refer to the instance variable
            System.out.println("Odd Number of Thread = " + i);
        }
        System.out.println("Odd Thread ends");
        return this; // Returning the current instance for method chaining
    }
}

class Th03Even extends Thread {
    private int limit;

    public Th03Even(int limit) {
        this.limit = limit; // Using 'this' to refer to the instance variable
    }

    public Th03Even printEvenNumbers() {
        System.out.println("Even Thread Start");
        for (int i = 0; i <= this.limit; i = i + 2) { // Using 'this' to refer to the instance variable
            System.out.println("Even Number of Thread = " + i);
        }
        System.out.println("Even Thread ends");
        return this; // Returning the current instance for method chaining
    }
}

public class Th03EvenOdd {
    public static void main(String[] args) {
        System.out.println("Main starts");

        Th03Odd oddThread = new Th03Odd(10); // Passing the limit
        oddThread.printOddNumbers(); // Method chaining
        Th03Even evenThread = new Th03Even(10); // Passing the limit
        evenThread.printEvenNumbers(); // Method chaining

        System.out.println("Main ends");
    }
}

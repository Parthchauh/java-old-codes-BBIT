class Copy {
    int a, b;

    // Default constructor
    Copy() {
        this.a = 0;
        this.b = 0;
    }

    // Copy constructor
    Copy(Copy other) {
        this.a = other.a;
        this.b = other.b;
    }

    void set_val(int a, int b) {
        this.a = a;
        this.b = b;
    }

    void disp() {
        System.out.println("Value of a and b is=" + a + ", " + b);
    }
}

public class MainCopy {
    public static void main(String[] args) {
        Copy ob1 = new Copy();
        ob1.set_val(10, 20);

        // Using copy constructor
        Copy ob2 = new Copy(ob1);
        
        // Displaying values of ob1 and ob2
        System.out.print("ob1: ");
        ob1.disp();
        System.out.print("ob2: ");
        ob2.disp();
    }
}

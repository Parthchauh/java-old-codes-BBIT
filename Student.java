public class Student {
    private int enrollmentNo;
    private String name;

    // Constructor
    public Student(int enrollmentNo, String name) {
        this.enrollmentNo = enrollmentNo;
        this.name = name;
    }

    // Getter method for name
    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        // Creating three objects of Student class
        Student student1 = new Student(1, "Alice");
        Student student2 = new Student(2, "Bob");
        Student student3 = new Student(3, "Charlie");

        // Displaying names of students
        System.out.println("Name of Student 1: " + student1.getName());
        System.out.println("Name of Student 2: " + student2.getName());
        System.out.println("Name of Student 3: " + student3.getName());
    }
}

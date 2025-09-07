import java.io.Serializable;

public class Passenger implements Serializable {
     private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String mobileNumber;

    public Passenger(String firstName, String lastName, int age, String gender, String mobileNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.mobileNumber = mobileNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
}

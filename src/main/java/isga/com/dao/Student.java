package isga.com.dao;

public class Student {
    private long id;
    private String firstName;
    private String lastName;
    private String dateBirth; // format: yyyy-MM-dd

    // JAXB needs a public no-argument constructor
    public Student() {
    }

    public Student(long id, String firstName, String lastName, String dateBirth) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateBirth = dateBirth;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDateBirth() {
        return dateBirth;
    }

    public void setDateBirth(String dateBirth) {
        this.dateBirth = dateBirth;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", firstName=" + firstName + ", lastName=" + lastName
                + ", dateBirth=" + dateBirth + "}";
    }
}

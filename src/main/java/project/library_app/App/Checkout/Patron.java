package project.library_app.App.Checkout;

public class Patron {

    private final String firstName;
    private final String lastName;
    private final int id;

    public Patron(String firstName, String lastName, int id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
    }

    public int getId() {
        return id;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
}

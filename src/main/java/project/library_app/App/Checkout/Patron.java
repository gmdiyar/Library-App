package project.library_app.App.Checkout;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import project.library_app.App.Cache.AppCache;

public class Patron {

    private final String firstName;
    private final String lastName;
    private final int age;
    private final int id;

    public Patron(String firstName, String lastName, int age, int id) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.id = id;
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
    public int getId() {
        return id;
    }

    public void add() {
        AppCache.getPatrons().add(this);
    }

    public Integer getItemCount() {
        return 0;
    }
}

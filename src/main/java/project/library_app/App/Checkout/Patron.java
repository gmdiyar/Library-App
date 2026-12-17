package project.library_app.App.Checkout;

import project.library_app.App.Cache.AppCache;
import project.library_app.Required.BoundedHistoryStack;

public class Patron {

    private final String firstName;
    private final String lastName;
    private final int age;
    private final int id;
    private final BoundedHistoryStack<CheckoutRecord> history = new BoundedHistoryStack<>(5);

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
    public BoundedHistoryStack<CheckoutRecord> getHistory() {
        return history;
    }

    public void add() {
        AppCache.getPatrons().add(this);
    }

    public Integer getItemCount() {
        int count = 0;
        for (CheckoutRecord record : AppCache.getLoans()) {
            if (record.getPatron() == this) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (#" + id + ")";
    }
}

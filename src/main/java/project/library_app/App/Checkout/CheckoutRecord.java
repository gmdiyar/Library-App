package project.library_app.App.Checkout;

import project.library_app.App.Medias.LibraryItem;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;

public class CheckoutRecord {

    private final LibraryItem item;
    private final Patron patron;
    private final LocalDate checkoutDate;
    private final LocalDate dueDate;

    public CheckoutRecord(LibraryItem item, Patron patron, LocalDate checkoutDate) {
        this.item = item;
        this.patron = patron;
        this.checkoutDate = checkoutDate;
        // Due date depends on the item type's loan period
        this.dueDate = checkoutDate.plusDays(item.getLoanPeriodDays());
    }

    // Nearest due date first, ties go by title
    public static final Comparator<CheckoutRecord> BY_DUE_DATE =
            Comparator.comparing(CheckoutRecord::getDueDate)
                    .thenComparing(r -> r.getItem().getTitle());

    public LibraryItem getItem() {
        return item;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    // Negative means the item is overdue
    public long getDaysUntilDue() {
        return ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
    }

    @Override
    public String toString() {
        return item.getTitle() + " -> " + patron.getFirstName() + " " + patron.getLastName()
                + " (out " + checkoutDate + ", due " + dueDate + ")";
    }
}

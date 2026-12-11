package project.library_app.App.Checkout;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Exceptions.HistoryFullException;
import project.library_app.App.Exceptions.ItemNotAvailableException;
import project.library_app.App.Exceptions.LibraryException;
import project.library_app.App.Medias.LibraryItem;

import java.time.LocalDate;

public class CheckoutLogic {

    public static CheckoutRecord checkout(Patron patron, LibraryItem item, LocalDate checkoutDate) {
        boolean alreadyOut = AppCache.getLoans().stream().anyMatch(r -> r.getItem().equals(item));
        if (alreadyOut) {
            throw new ItemNotAvailableException(item.getTitle() + " is already checked out.");
        }

        CheckoutRecord record = new CheckoutRecord(item, patron, checkoutDate);
        item.recordCheckout();
        AppCache.getLoans().add(record);

        try {
            patron.getHistory().push(record);
        } catch (HistoryFullException e) {
            System.out.println(e.getMessage());
        }

        return record;
    }

    public static void placeHold(Patron patron, LibraryItem item) {
        CheckoutRecord current = AppCache.getLoans().stream()
                .filter(r -> r.getItem().equals(item)).findFirst().orElse(null);

        if (current == null)
            throw new LibraryException(item.getTitle() + " is available, just check it out.");
        if (current.getPatron() == patron)
            throw new LibraryException(patron + " already has " + item.getTitle() + ".");
        if (item.getHolds().contains(patron))
            throw new LibraryException(patron + " is already waiting for " + item.getTitle() + ".");

        item.getHolds().enqueue(patron);
    }

    public static CheckoutRecord returnItem(CheckoutRecord record) {
        AppCache.getLoans().remove(record);
        LibraryItem item = record.getItem();
        if (item.getHolds().isEmpty()) return null;
        return checkout(item.getHolds().dequeue(), item, LocalDate.now());
    }
}

package project.library_app.App.Checkout;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Exceptions.HistoryFullException;
import project.library_app.App.Exceptions.HoldLimitExceededException;
import project.library_app.App.Exceptions.ItemNotAvailableException;
import project.library_app.App.Exceptions.LibraryException;
import project.library_app.App.Medias.LibraryItem;

import java.time.LocalDate;

public class CheckoutLogic {

    public static CheckoutRecord findLoan(LibraryItem item) {
        for (CheckoutRecord record : AppCache.getLoans()) {
            if (record.getItem().equals(item)) {
                return record;
            }
        }
        return null;
    }

    public static CheckoutRecord checkout(Patron patron, LibraryItem item, LocalDate checkoutDate) {
        if (findLoan(item) != null) {
            throw new ItemNotAvailableException(item.getTitle() + " is already checked out");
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
        CheckoutRecord loan = findLoan(item);
        if (loan != null && loan.getPatron() == patron) {
            throw new LibraryException(patron + " already has " + item.getTitle());
        }
        if (item.getHolds().contains(patron)) {
            throw new LibraryException(patron + " is already on hold for " + item.getTitle());
        }

        int holds = 0;
        for (LibraryItem i : AppCache.getCatalog()) {
            if (i.getHolds().contains(patron)) {
                holds++;
            }
        }
        if (holds >= 3) {
            throw new HoldLimitExceededException(patron + " already has 3 holds");
        }
        item.getHolds().enqueue(patron);
    }

    public static CheckoutRecord returnItem(CheckoutRecord record) {
        LibraryItem item = record.getItem();
        AppCache.getLoans().remove(record);

        if (item.getHolds().isEmpty()) {
            return null;
        }
        Patron next = item.getHolds().dequeue();
        return checkout(next, item, LocalDate.now());
    }
}

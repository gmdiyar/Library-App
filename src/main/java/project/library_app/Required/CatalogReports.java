package project.library_app.Required;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Checkout.CheckoutRecord;
import project.library_app.App.Medias.Book;
import project.library_app.App.Medias.LibraryItem;

import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class CatalogReports {

    public static void printReports() {
        printTop5();
        printByAuthor();
        printOverdue();
        printAvailable();
    }

    public static void printTop5() {
        System.out.println("----------- Top 5 Most Checked Out: -----------");
        AppCache.getCatalog().stream()
                .sorted(CatalogSort.BY_CHECKOUT_COUNT)
                .limit(5)
                .forEach(item -> System.out.println(item.getTitle() + ": " + item.getUnitsLent()));
    }

    // TreeMap in printByAuthor()
    // The TreeMap passed to groupingBy() keeps the author names sorted as they
    // are inserted, so the books by author report returns/prints alphabetically
    // without the need for an extra step to sort. I could have used a HashMap
    // for a faster put/get time O(1), but it would have inserted the authors at
    // random. The time difference is small enough in this case to sacrifice,
    // and it's unnoticeable for this scale.
    public static void printByAuthor() {
        System.out.println("----------- Books By Author: -----------");
        TreeMap<String, List<String>> authors = AppCache.getBooks().stream()
                .collect(Collectors.groupingBy(Book::getAuthor, TreeMap::new,
                        Collectors.mapping(Book::getTitle, Collectors.toList())));
        authors.forEach((author, titles) -> System.out.println(author + ": " + titles));
    }

    public static void printOverdue() {
        System.out.println("----------- Patrons With Overdue Items: -----------");
        AppCache.getLoans().stream()
                .filter(r -> r.getDaysUntilDue() < 0)
                .sorted(CheckoutRecord.BY_DUE_DATE)
                .forEach(r -> System.out.println(r.getPatron() + ": " + r.getItem().getTitle()
                        + ", " + -r.getDaysUntilDue() + " days overdue"));
    }

    // HashSet in printAvailable()
    // I put the checked-out items in a Hash Set so each contains() call is
    // O(1). This makes the report O(n+m) instead of O(n*m) where n is the
    // catalogue size and m is the number of active loans. The reason I didn't
    // use a TreeSet is because it compares items by title so two different
    // items with the same title would count as duplicates.
    public static void printAvailable() {
        System.out.println("----------- Available Items: -----------");
        HashSet<LibraryItem> checkedOut = AppCache.getLoans().stream()
                .map(r -> r.getItem())
                .collect(Collectors.toCollection(HashSet::new));
        AppCache.getCatalog().stream()
                .filter(item -> !checkedOut.contains(item))
                .forEach(item -> System.out.println(item.getTitle()));
    }
}
